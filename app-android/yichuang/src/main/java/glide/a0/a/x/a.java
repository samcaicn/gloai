package glide.a0.a.x;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.servermanager.AbsServerManager;
import com.volcengine.zeus.service.client.ServiceManagerNative;
import glide.a0.a.g;
import glide.a0.a.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static final Map<String, Boolean> c = new ConcurrentHashMap();
    public static final Map<String, h> d = new ConcurrentHashMap();
    public static g e;

    /* renamed from: glide.a0.a.x.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0017a implements IBinder.DeathRecipient {
        public final /* synthetic */ String a;
        public final /* synthetic */ IBinder b;

        public C0017a(String str, IBinder iBinder) {
            this.a = str;
            this.b = iBinder;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            a.c.put(this.a, Boolean.FALSE);
            ZeusLogger.w(ZeusLogger.TAG_SERVER, "generateServerManager binderDied.");
            HashMap<ServiceConnection, HashSet<ComponentName>> hashMap = ServiceManagerNative.getInstance().process2ConnAndService.get(this.b);
            for (ServiceConnection serviceConnection : hashMap.keySet()) {
                Iterator<ComponentName> it = hashMap.get(serviceConnection).iterator();
                while (it.hasNext()) {
                    serviceConnection.onServiceDisconnected(it.next());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0095 A[Catch: RemoteException -> 0x009a, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x009a, blocks: (B:14:0x0056, B:23:0x0090, B:26:0x0095, B:28:0x0077, B:31:0x0081), top: B:13:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[Catch: RemoteException -> 0x009a, TryCatch #0 {RemoteException -> 0x009a, blocks: (B:14:0x0056, B:23:0x0090, B:26:0x0095, B:28:0x0077, B:31:0x0081), top: B:13:0x0056 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.IInterface a(java.lang.String r6, java.lang.String r7) {
        /*
            boolean r0 = com.volcengine.zeus.Zeus.hasInit()
            if (r0 == 0) goto Lb3
            java.util.HashMap r0 = com.volcengine.zeus.Zeus.getServerManagerHashMap()
            java.lang.Object r0 = r0.get(r7)
            android.content.pm.ProviderInfo r0 = (android.content.pm.ProviderInfo) r0
            if (r0 == 0) goto La3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "content://"
            r1.<init>(r2)
            java.lang.String r0 = r0.authority
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.app.Application r1 = com.volcengine.zeus.Zeus.getAppApplication()
            android.content.ContentResolver r1 = r1.getContentResolver()
            java.lang.String r2 = "query_binder"
            r3 = 0
            android.os.Bundle r0 = r1.call(r0, r2, r6, r3)
            if (r0 == 0) goto L4d
            java.lang.Class<com.volcengine.zeus.servermanager.AbsServerManager> r1 = com.volcengine.zeus.servermanager.AbsServerManager.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            r0.setClassLoader(r1)
            java.lang.String r1 = "binder"
            android.os.Parcelable r0 = r0.getParcelable(r1)
            com.volcengine.zeus.servermanager.a r0 = (com.volcengine.zeus.servermanager.a) r0
            if (r0 == 0) goto L4d
            android.os.IBinder r0 = r0.a
            goto L4e
        L4d:
            r0 = r3
        L4e:
            if (r0 == 0) goto La2
            boolean r1 = r0.isBinderAlive()
            if (r1 == 0) goto La2
            glide.a0.a.x.a$a r1 = new glide.a0.a.x.a$a     // Catch: android.os.RemoteException -> L9a
            r1.<init>(r7, r0)     // Catch: android.os.RemoteException -> L9a
            r2 = 0
            r0.linkToDeath(r1, r2)     // Catch: android.os.RemoteException -> L9a
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = glide.a0.a.x.a.c     // Catch: android.os.RemoteException -> L9a
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: android.os.RemoteException -> L9a
            r1.put(r7, r4)     // Catch: android.os.RemoteException -> L9a
            r7 = -1
            int r1 = r6.hashCode()     // Catch: android.os.RemoteException -> L9a
            r4 = -807062458(0xffffffffcfe53446, float:-7.6908165E9)
            r5 = 1
            if (r1 == r4) goto L81
            r2 = 1984153269(0x7643c6b5, float:9.927033E32)
            if (r1 == r2) goto L77
            goto L8a
        L77:
            java.lang.String r1 = "service"
            boolean r6 = r6.equals(r1)     // Catch: android.os.RemoteException -> L9a
            if (r6 == 0) goto L8a
            r2 = 1
            goto L8b
        L81:
            java.lang.String r1 = "package"
            boolean r6 = r6.equals(r1)     // Catch: android.os.RemoteException -> L9a
            if (r6 == 0) goto L8a
            goto L8b
        L8a:
            r2 = -1
        L8b:
            if (r2 == 0) goto L95
            if (r2 == r5) goto L90
            goto La2
        L90:
            glide.a0.a.h r6 = glide.a0.a.h.a.g(r0)     // Catch: android.os.RemoteException -> L9a
            return r6
        L95:
            glide.a0.a.g r6 = glide.a0.a.g.a.g(r0)     // Catch: android.os.RemoteException -> L9a
            return r6
        L9a:
            r6 = move-exception
            java.lang.String r7 = "Zeus/server_zeus"
            java.lang.String r0 = "generateServerManager failed."
            com.volcengine.zeus.log.ZeusLogger.errReport(r7, r0, r6)
        La2:
            return r3
        La3:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "宿主中没有找对对应进程的serverManager "
            java.lang.String r7 = r0.concat(r7)
            r6.<init>(r7)
            throw r6
        Lb3:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r0 = "generateServerManager 请先初始化Zeus, processName:"
            java.lang.String r7 = r0.concat(r7)
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a0.a.x.a.a(java.lang.String, java.lang.String):android.os.IInterface");
    }

    public static g b() {
        Boolean bool = c.get("main");
        if (bool == null || !bool.booleanValue()) {
            e = null;
        }
        if (e == null) {
            synchronized (b) {
                g gVar = (g) a(AbsServerManager.PACKAGE_QUERY_BINDER, "main");
                if (gVar == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getPackageManager failed!!!");
                    return null;
                }
                e = gVar;
            }
        }
        return e;
    }

    public static h c(String str) {
        Boolean bool = c.get(str);
        if (bool == null || !bool.booleanValue()) {
            d.remove(str);
        }
        Map<String, h> map = d;
        if (map.get(str) == null) {
            synchronized (a) {
                h hVar = (h) a(AbsServerManager.SERVICE_QUERY_BINDER, str);
                if (hVar == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getServiceManager failed!!!");
                    return null;
                }
                map.put(str, hVar);
            }
        }
        return map.get(str);
    }
}
