package com.mob.tools.b;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.C0244r;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class j {
    public static volatile IBinder a = null;
    private static int b = 0;
    private static volatile int c = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #2 {all -> 0x0059, blocks: (B:23:0x006c, B:24:0x0070, B:14:0x0051, B:17:0x0055, B:6:0x0027, B:8:0x003f, B:10:0x0045, B:18:0x004a), top: B:2:0x0021, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055 A[Catch: all -> 0x0059, TRY_LEAVE, TryCatch #2 {all -> 0x0059, blocks: (B:23:0x006c, B:24:0x0070, B:14:0x0051, B:17:0x0055, B:6:0x0027, B:8:0x003f, B:10:0x0045, B:18:0x004a), top: B:2:0x0021, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set<java.lang.String> a(android.content.Context r5, int r6) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            android.os.HandlerThread r1 = new android.os.HandlerThread
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = com.mob.commons.z.a
            r2.append(r3)
            java.lang.String r3 = "XPL-1"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            r1.start()
            r2 = 1
            r3 = 18
            r4 = 0
            if (r6 == r2) goto L4a
            r2 = 4
            if (r6 == r2) goto L27
            goto L4f
        L27:
            java.lang.String r6 = "005_ce4eDchfccf"
            java.lang.String r6 = com.mob.commons.C0244r.b(r6)     // Catch: java.lang.Throwable -> L62
            com.mob.tools.b.c r2 = com.mob.tools.b.c.a(r5)     // Catch: java.lang.Throwable -> L62
            com.mob.tools.b.a r2 = r2.d()     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = r2.m()     // Catch: java.lang.Throwable -> L62
            boolean r6 = r6.equalsIgnoreCase(r2)     // Catch: java.lang.Throwable -> L62
            if (r6 != 0) goto L4f
            boolean r6 = a()     // Catch: java.lang.Throwable -> L62
            if (r6 == 0) goto L4f
            java.util.Set r5 = a(r5, r1)     // Catch: java.lang.Throwable -> L62
            goto L4e
        L4a:
            java.util.Set r5 = a(r5, r2, r1)     // Catch: java.lang.Throwable -> L62
        L4e:
            r4 = r5
        L4f:
            if (r0 < r3) goto L55
            r1.quitSafely()     // Catch: java.lang.Throwable -> L59
            goto L73
        L55:
            r1.quit()     // Catch: java.lang.Throwable -> L59
            goto L73
        L59:
            r5 = move-exception
            com.mob.tools.log.NLog r6 = com.mob.tools.MobLog.getInstance()
            r6.d(r5)
            goto L73
        L62:
            r5 = move-exception
            com.mob.tools.log.NLog r6 = com.mob.tools.MobLog.getInstance()     // Catch: java.lang.Throwable -> L74
            r6.d(r5)     // Catch: java.lang.Throwable -> L74
            if (r0 < r3) goto L70
            r1.quitSafely()     // Catch: java.lang.Throwable -> L59
            goto L73
        L70:
            r1.quit()     // Catch: java.lang.Throwable -> L59
        L73:
            return r4
        L74:
            r5 = move-exception
            if (r0 < r3) goto L7b
            r1.quitSafely()     // Catch: java.lang.Throwable -> L7f
            goto L87
        L7b:
            r1.quit()     // Catch: java.lang.Throwable -> L7f
            goto L87
        L7f:
            r6 = move-exception
            com.mob.tools.log.NLog r0 = com.mob.tools.MobLog.getInstance()
            r0.d(r6)
        L87:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.tools.b.j.a(android.content.Context, int):java.util.Set");
    }

    private static Parcelable.Creator<?> b() {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(C0244r.b("030cdKcbcicjchcbckSbLcjQdhedhEck2iIceckfkTcbFdg%cOdiLeQdd>dJdecj")), C0244r.b("007Idcfifhecebfgfi"));
    }

    private static int c() {
        if (c != Integer.MIN_VALUE) {
            return c;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                int intValue = ((Integer) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C0244r.b("021cdBcbcicjchcbckcjehckdjehAe9ciej0cd:cb;fe")), C0244r.b("009Ndi%eh*djehMeZciddcb"), new Object[]{Integer.valueOf(Process.myUid())}, new Class[]{Integer.TYPE})).intValue();
                c = intValue;
                return intValue;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return 0;
    }

    public static Set<String> a(Context context, HandlerThread handlerThread) {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        if (com.mob.commons.d.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C0244r.b("002Dch d") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, "err" + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                a(context, C0244r.b("007icb:dg.c.di>e"), new String[]{C0244r.b("004fXchehUh"), "packages"}, file2, file3, file4, handlerThread);
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                String b2 = C0244r.b("008icb7dgJcYdiOej");
                                for (String readLine = bufferedReader2.readLine(); readLine != null; readLine = bufferedReader2.readLine()) {
                                    String trim = readLine.trim();
                                    if (trim.length() > b2.length() && trim.substring(0, b2.length()).equalsIgnoreCase(b2)) {
                                        String trim2 = trim.substring(b2.length()).trim();
                                        if (!TextUtils.isEmpty(trim2)) {
                                            hashSet.add(trim2);
                                        }
                                    }
                                }
                                v.a(bufferedReader2, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                return hashSet;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                v.a(bufferedReader, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    v.a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    public static Set<String> a(Context context, boolean z, HandlerThread handlerThread) {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader = null;
        if (com.mob.commons.d.b()) {
            File file = new File(context.getFilesDir(), ".tmp11");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, C0244r.b("002'ch:d") + System.currentTimeMillis());
            File file3 = new File(file, "out" + System.currentTimeMillis());
            File file4 = new File(file, "err" + System.currentTimeMillis());
            if (file3.exists()) {
                file3.delete();
            }
            try {
                if (z) {
                    a(context, C0244r.b("007icbAdg_c7di@e"), new String[]{C0244r.b("016Qcdcf4e>cidbgjLcbhWchccchBhPchPe eh"), "-a", C0244r.b("026cdDcbcicjchcbckch$dhedhAckGcbhJchcjEd(ckgbecdddf"), "--user", "0"}, file2, file3, file4, handlerThread);
                } else {
                    a(context, C0244r.b("007icbXdg_cDdi2e"), new String[]{C0244r.b("016$cdcfFe%cidbgj[cbh_chccch7h=chBe%eh"), "-a", C0244r.b("026cd5cbcicjchcbckchJdhedh5ckPcbhOchcjSd@ckgbecdddf"), "-c", C0244r.b("032cd4cbcicjchcbckch;dhedhOck0bche>dicjcidbckedecdjdfdcejfhfi"), "--user", "0"}, file2, file3, file4, handlerThread);
                }
                if (file3.exists() && file3.length() > 0) {
                    HashSet hashSet = new HashSet();
                    fileInputStream = new FileInputStream(file3);
                    try {
                        inputStreamReader = new InputStreamReader(fileInputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                String b2 = C0244r.b("012icb(dg>c)diFeJdf:c)ceWe1hh");
                                for (String readLine = bufferedReader2.readLine(); readLine != null; readLine = bufferedReader2.readLine()) {
                                    String trim = readLine.trim();
                                    if (trim.length() > b2.length() && trim.substring(0, b2.length()).equalsIgnoreCase(b2)) {
                                        String trim2 = trim.substring(b2.length()).trim();
                                        if (!TextUtils.isEmpty(trim2)) {
                                            hashSet.add(trim2);
                                        }
                                    }
                                }
                                v.a(bufferedReader2, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                return hashSet;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                v.a(bufferedReader, inputStreamReader, fileInputStream);
                                file2.delete();
                                file3.delete();
                                file4.delete();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = null;
                    }
                } else {
                    v.a(null, null, null);
                    file2.delete();
                    file3.delete();
                    file4.delete();
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    private static int a(Context context, String str, String[] strArr, File file, File file2, File file3, HandlerThread handlerThread) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        Object a2;
        FileOutputStream fileOutputStream3 = null;
        try {
            IBinder iBinder = (IBinder) com.mob.tools.a.d.a(context).a(C0244r.b("025cdXcbcicjchcbckcjehckdk.e,ciccch_beTgb)cdc+diRe ci"), (Object) null, C0244r.b("0101diMeh@dkDeCciccch[be"), new Class[]{String.class}, new Object[]{str}, (Object[]) null);
            if (iBinder == null || (a2 = com.mob.tools.a.d.a(context).a(C0244r.b("024cd5cbcicjchcbckcjehckdkIgeff^dc6cff2ee$cb3dg"))) == null) {
                v.a(null, null, null);
                return -1;
            }
            FileOutputStream fileOutputStream4 = new FileOutputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream2 = new FileOutputStream(file3);
                    try {
                        com.mob.tools.a.d.a(context).a(IBinder.class, iBinder, C0244r.b("0126ehFgeff'dccjceceAcd]cb"), new Class[]{FileDescriptor.class, FileDescriptor.class, FileDescriptor.class, String[].class, Class.forName(C0244r.b("024cdHcbcicjchcbckcjehckdk9geffBdcHcffGeeZcb7dg")), ResultReceiver.class}, new Object[]{fileOutputStream4.getFD(), fileOutputStream.getFD(), fileOutputStream2.getFD(), strArr, a2, new ResultReceiver(new Handler(handlerThread.getLooper()))}, (Object[]) null);
                        v.a(fileOutputStream4, fileOutputStream, fileOutputStream2);
                        return 0;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream3 = fileOutputStream4;
                        v.a(fileOutputStream3, fileOutputStream, fileOutputStream2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                fileOutputStream2 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileOutputStream2 = null;
        }
    }

    public static Object a(Context context, String str, int i) {
        return a(context, str, i, c(), a(context));
    }

    private static Object a(Context context, String str, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        if (a == null) {
            a = (IBinder) com.mob.tools.a.d.a(context).a(C0244r.b("025cd5cbcicjchcbckcjehckdk,e.ciccchRbe;gbKcdcZdiRe8ci"), (Object) null, C0244r.b("010KdiWeh[dk?e@ciccchAbe"), new Class[]{String.class}, new Object[]{C0244r.b("007icb5dg>cAdi0e")}, (Object[]) null);
        }
        if (a == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0244r.b("034cd6cbcicjchcbck]bVcj]dhedh?ck7i@ceckddfk>cb6dg]c)di*e4gbAcdcFdi3e+ci"));
            obtain.writeString(str);
            obtain.writeInt(i);
            obtain.writeInt(i2);
            a.transact(i3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readTypedObject(b());
        } finally {
            obtain2.recycle();
            obtain.recycle();
            com.mob.tools.a.d.a(context).b(context);
        }
    }

    private static int a(Context context) {
        int i = b;
        if (i != 0) {
            return i;
        }
        int intValue = ((Integer) com.mob.tools.a.d.a(context).a(C0244r.b("034cd=cbcicjchcbckMb2cjSdhedhUck'i1ceckddfkRcbMdg(c4di3eKgb9cdc]di[eSci") + "$" + C0244r.b("004:dkTh3cfee"), C0244r.b("026;ebfiecdfdkecdcebddfgdfcgdi(eh'fkCcb3dg<c1di$e8dd0d)decj"), null, 0)).intValue();
        b = intValue;
        return intValue;
    }

    public static boolean a() {
        try {
            if (!C0244r.b("006g2cf4cNef_eHch").equalsIgnoreCase(DH.SyncMtd.getManufacturer())) {
                return true;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final int[] iArr = new int[1];
            DH.requester(MobSDK.getContext()).getHmOsDetailedVer().request(new DH.DHResponder() { // from class: com.mob.tools.b.j.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    String hmOsDetailedVer = dHResponse.getHmOsDetailedVer();
                    if (hmOsDetailedVer == null) {
                        hmOsDetailedVer = "";
                    }
                    iArr[0] = "3.0.0.200".compareTo(hmOsDetailedVer);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
            return iArr[0] > 0;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return true;
        }
    }
}
