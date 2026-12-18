package com.mob.tools.b_;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.mob.commons.a_.l;
import com.mob.commons.s;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.ReflectHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class h {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        private final Object a;

        public a(Object obj) {
            this.a = obj;
        }

        public float a() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("011^ej$fi[fdNccOdgdj[dcOec"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public double b() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("011<ej9fiDfeYdiAdi<iSdgdc?f"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public double c() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("012?ej!fi=fedkPeDejdiIi$dgdc^f"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public long d() {
            return ((Long) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("007PejCfiQfcdidf9f"), 0L, new Object[0])).longValue();
        }

        public String e() {
            return (String) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("0110ejMfiCgldjdkdddidcLfHdj"), null, new Object[0]);
        }

        public double f() {
            return ((Double) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("011YejWfiSfd'giYdi6iSdgdc[f"), Double.valueOf(0.0d), new Object[0])).doubleValue();
        }

        public float g() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("010Iej6fi)fjBfdHdjdi%e5ej"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public float h() {
            return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("008?ejHfi;elCjffHdc"), Float.valueOf(0.0f), new Object[0])).floatValue();
        }

        public boolean i() {
            if (Build.VERSION.SDK_INT >= 26) {
                return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("019hdEfigkEf5dj9iQdiMcdg[fd4cc)dgdjIdc9ec"), Boolean.FALSE, new Object[0])).booleanValue();
            }
            return false;
        }

        public float j() {
            if (Build.VERSION.SDK_INT >= 26) {
                return ((Float) ReflectHelper.invokeInstanceMethodNoThrow(this.a, s.a("0254ej5fiRgk0f6djSi[di9cdg(fd6ccTdgdjWdc!echcLfif^djfi"), Float.valueOf(0.0f), new Object[0])).floatValue();
            }
            return 0.0f;
        }

        public float a(Object obj) {
            if (obj != null) {
                try {
                    return ((Float) ReflectHelper.invokeInstanceMethod(this.a, s.a("010;dcdifi=idecf5fcdk"), new Object[]{obj}, new Class[]{Class.forName(s.a("025deIdcdjdkdidcdl!g_dkHcdi]didk8eOdlfedk2cdi-didk.e"))})).floatValue();
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return 0.0f;
        }
    }

    public static Object a(Context context, String str) {
        int i;
        int i2;
        int i3;
        Object a2;
        Parcel parcel;
        Parcel parcel2;
        if (!com.mob.commons.d.f() || !com.mob.tools.utils.f.a().a(str) || (i = Build.VERSION.SDK_INT) < 23) {
            return null;
        }
        com.mob.tools.a_.d a3 = com.mob.tools.a_.d.a(context);
        if (i >= 31) {
            Object a4 = a3.a(s.a("036de1dcdjdkdidcdl6gKdkKcdi'didk+eIdlfeAdNfiNi:fedk<cdiXdidkVe^gjFf(dedg*f5fiLi") + "$" + s.a("007]fjdgdiVgOdcCf)dj"));
            if (a4 != null) {
                i3 = 0;
                i2 = 1;
                a2 = a3.a(s.a("036deXdcdjdkdidcdlKgFdkQcdiYdidk3e0dlfe:dDfi0iNfedkZcdiOdidkHe[gjWfGdedg1fPfiTi") + "$" + s.a("007!fjdgdiZgLdcDfOdj"), a4, s.a("005Bffdgdi>g,dc"), (Class[]) null, (Object[]) null, (Object[]) null);
            } else {
                i2 = 1;
                i3 = 0;
                a2 = null;
            }
        } else {
            i2 = 1;
            i3 = 0;
            a2 = a3.a(s.a("032deYdcdjdkdidcdl0g<dk3cdiMdidkVeUdlfedk^cdi1didkMe^gjMfUdedgQfBfi[i"), (Object) null, s.a("028c1djVfdifWgcdjdkdfflYfj$dj!fcdif0dcgldjdkdddidc[fVdj"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, (Object[]) null);
        }
        Object obj = a2;
        int intValue = ((Integer) a3.a(s.a("033deAdcdjdkdidcdlPgUdkYcdi$didk>e:dleefedk@cdi[didk'e<hcKdedDejQf;dj") + "$" + s.a("004Jel(iSdgff"), s.a("027;fcgjfdegelfdedfceeghegdhejZfiBfeHd9fi4i2fedk%cdiOdidk e"), null, -1)).intValue();
        String a5 = s.a("025deAdcdjdkdidcdldkfidlel9fTdjdddi$cfEhc(ded ej(f_dj");
        String a6 = s.a("010AejQfi*el8fJdjdddiYcf");
        Class[] clsArr = new Class[i2];
        clsArr[i3] = String.class;
        Object[] objArr = new Object[i2];
        objArr[i3] = s.a("008gZdk$cdi7didk)e");
        IBinder iBinder = (IBinder) a3.a(a5, (Object) null, a6, clsArr, objArr, (Object[]) null);
        if (obj == null || iBinder == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(s.a("033de0dcdjdkdidcdl$gQdk1cdi>didkOe2dleefedk cdiWdidkHe$hcVdedXejOfPdj"));
            if (i >= 31) {
                obtain.writeString(str);
                obtain.writeTypedObject((Parcelable) obj, i3);
                parcel = obtain2;
                parcel2 = obtain;
            } else {
                obtain.writeInt(i2);
                Class<?> cls = obj.getClass();
                String a7 = s.a("013_fgdjdiMifWfcdkglCd)dj<cfg");
                Class[] clsArr2 = new Class[2];
                clsArr2[i3] = Parcel.class;
                clsArr2[i2] = Integer.TYPE;
                Object[] objArr2 = new Object[2];
                objArr2[i3] = obtain;
                objArr2[i2] = Integer.valueOf(i3);
                parcel = obtain2;
                parcel2 = obtain;
                try {
                    a3.a(cls, obj, a7, clsArr2, objArr2, (Object[]) null);
                } catch (Throwable th) {
                    th = th;
                    com.mob.tools.a_.d.a(context).b(context);
                    parcel.recycle();
                    parcel2.recycle();
                    throw th;
                }
            }
            parcel2.writeString(context.getPackageName());
            if (i >= 30) {
                parcel2.writeString(context.getAttributionTag());
            }
            iBinder.transact(intValue, parcel2, parcel, i3);
            parcel.readException();
            Object readTypedObject = parcel.readTypedObject(a());
            com.mob.tools.a_.d.a(context).b(context);
            parcel.recycle();
            parcel2.recycle();
            return readTypedObject;
        } catch (Throwable th2) {
            th = th2;
            parcel = obtain2;
            parcel2 = obtain;
        }
    }

    private static Parcelable.Creator<?> a() {
        return (Parcelable.Creator) ReflectHelper.getStaticField(ReflectHelper.importClass(s.a("025deBdcdjdkdidcdlPg:dk2cdi=didkRe;dlfedk_cdiRdidk$e")), s.a("007;edgjgifdfcghgj"));
    }

    public static Object a(Context context, String str, long j) {
        String str2;
        int i;
        Object a2;
        Parcel parcel;
        Parcel parcel2;
        Parcel parcel3;
        Parcel parcel4;
        char c;
        Object obj;
        Object a3;
        int i2 = Build.VERSION.SDK_INT;
        if (!com.mob.commons.d.e() || !com.mob.tools.utils.f.a().a(str) || i2 < 23) {
            return null;
        }
        com.mob.tools.a_.d a4 = com.mob.tools.a_.d.a(context);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Object[] objArr = new Object[1];
        if (i2 >= 31) {
            Object a5 = a4.a(s.a("032dePdcdjdkdidcdlDgHdkScdiJdidk9e2dlfedkQcdi6didk^e8gjBfGdedg3fEfi0i") + "$" + s.a("007Tfjdgdi3gDdc8fWdj"), new Class[]{Long.TYPE}, new Object[]{0L});
            if (a5 != null) {
                i = 0;
                str2 = "$";
                a2 = a4.a(s.a("032de=dcdjdkdidcdl;g0dkRcdiXdidk3e6dlfedk9cdi4didk9e(gj'fIdedg$f6fi@i") + "$" + s.a("007)fjdgdiKg6dcBf^dj"), a5, s.a("005Uffdgdi7g_dc"), (Class[]) null, (Object[]) null, (Object[]) null);
            } else {
                str2 = "$";
                i = 0;
                a2 = null;
            }
        } else {
            str2 = "$";
            i = 0;
            a2 = a4.a(s.a("032deVdcdjdkdidcdlKg=dkUcdiGdidkTeIdlfedk+cdi+didk[e:gjYfCdedg7f?fiFi"), (Object) null, s.a("028c;dj'fdif,gcdjdkdffl)fj+djPfcdif*dcgldjdkdddidc@fEdj"), new Class[]{String.class, Long.TYPE, Float.TYPE, Boolean.TYPE}, new Object[]{str, 0, 0, Boolean.TRUE}, (Object[]) null);
        }
        Object obj2 = a2;
        String a6 = s.a("025de:dcdjdkdidcdldkfidlelNf@djdddiMcf2hc?dedOejYf3dj");
        String a7 = s.a("010<ej8fiUelHf$djdddi0cf");
        Class[] clsArr = new Class[1];
        clsArr[i] = String.class;
        Object[] objArr2 = new Object[1];
        objArr2[i] = s.a("008gQdkQcdiUdidkUe");
        IBinder iBinder = (IBinder) a4.a(a6, (Object) null, a7, clsArr, objArr2, (Object[]) null);
        if (obj2 == null || iBinder == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(s.a("033deUdcdjdkdidcdlJg5dk>cdiXdidkYe$dleefedkScdiTdidkWe:hc$ded1ej8fFdj"));
            if (i2 >= 31) {
                try {
                    obtain.writeString(str);
                    obtain.writeTypedObject((Parcelable) obj2, i);
                    Consumer consumer = new Consumer() { // from class: com.mob.tools.b_.h.1
                        @Override // java.util.function.Consumer
                        public void accept(Object obj3) {
                            try {
                                objArr[0] = obj3;
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    };
                    StringBuilder sb = new StringBuilder(s.a("032deSdcdjdkdidcdl]g-dk^cdiUdidkEeVdlfedkYcdi5didk[e1hcNdedEej5f-dj"));
                    String str3 = str2;
                    sb.append(str3);
                    sb.append(s.a("027-idMfi0eddgdjdj^fei4fedk4cdiZdidk<eDfcdj9de>fiRjSdkdjKi"));
                    String sb2 = sb.toString();
                    Class[] clsArr2 = new Class[3];
                    clsArr2[i] = Executor.class;
                    clsArr2[1] = Consumer.class;
                    clsArr2[2] = CancellationSignal.class;
                    Object[] objArr3 = new Object[3];
                    objArr3[i] = Executors.newSingleThreadExecutor();
                    objArr3[1] = consumer;
                    objArr3[2] = null;
                    Object a8 = a4.a(sb2, clsArr2, objArr3);
                    String a9 = s.a("012i@dkgj$fcfWdiddOf)djeedc");
                    Class[] clsArr3 = new Class[1];
                    clsArr3[i] = Object.class;
                    Object[] objArr4 = new Object[1];
                    objArr4[i] = consumer;
                    parcel3 = obtain;
                    try {
                        String str4 = (String) a4.a(AppOpsManager.class, (Object) null, a9, clsArr3, objArr4, (Object[]) null);
                        if (TextUtils.isEmpty(str4)) {
                            parcel4 = obtain2;
                        } else {
                            parcel3.writeStrongInterface((IInterface) a8);
                            parcel3.writeString(context.getPackageName());
                            parcel3.writeString(context.getAttributionTag());
                            parcel3.writeString(str4);
                            parcel4 = obtain2;
                            try {
                                iBinder.transact(((Integer) a4.a(s.a("033de<dcdjdkdidcdl>g@dk<cdiXdidkXeJdleefedkXcdiYdidk7eUhcBded(ejXfSdj") + str3 + s.a("004(elWi(dgff"), s.a("0305fcgjfdegelfdedfceeghegdhej3fiPeddgdjdj<fei,fedk'cdi_didkBe"), null, -1)).intValue(), parcel3, parcel4, 0);
                            } catch (Throwable th) {
                                th = th;
                                parcel = parcel4;
                                parcel2 = parcel3;
                                parcel.recycle();
                                parcel2.recycle();
                                com.mob.tools.a_.d.a(context).b(context);
                                throw th;
                            }
                        }
                        parcel = parcel4;
                        parcel2 = parcel3;
                        c = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        parcel2 = parcel3;
                        parcel = obtain2;
                        parcel.recycle();
                        parcel2.recycle();
                        com.mob.tools.a_.d.a(context).b(context);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    parcel3 = obtain;
                    parcel = obtain2;
                }
            } else {
                String str5 = str2;
                try {
                    obtain.writeInt(1);
                    try {
                        a4.a(obj2.getClass(), obj2, s.a("013UfgdjdiKif4fcdkglKd6djTcfg"), new Class[]{Parcel.class, Integer.TYPE}, new Object[]{obtain, 0}, (Object[]) null);
                        HashMap hashMap = new HashMap();
                        final int identityHashCode = System.identityHashCode(hashMap);
                        try {
                            hashMap.put(s.a("0177dk)eQfedk7cdi0didk%eCed-hde;ej'fKdc"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.b_.h.2
                                @Override // com.mob.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr5) {
                                    if (objArr5 != null) {
                                        try {
                                            if (objArr5.length > 0) {
                                                MobLog.getInstance().d("[212] oncge" + objArr5[0], new Object[0]);
                                                if ((objArr5[0] instanceof List) && ((List) objArr5[0]).size() > 0) {
                                                    objArr[0] = ((List) objArr5[0]).get(r5.size() - 1);
                                                } else {
                                                    objArr[0] = objArr5[0];
                                                }
                                            }
                                        } finally {
                                            try {
                                            } catch (Throwable th4) {
                                            }
                                        }
                                    }
                                    countDownLatch.countDown();
                                    return null;
                                }
                            });
                            hashMap.put("equals", new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.b_.h.3
                                @Override // com.mob.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr5) {
                                    if (objArr5 != null) {
                                        if (objArr5[0] != null) {
                                            return Boolean.valueOf(objArr5[0].hashCode() == identityHashCode);
                                        }
                                    }
                                    return Boolean.FALSE;
                                }
                            });
                            hashMap.put(s.a("008hd*fiShDeddkdc?f"), new ReflectHelper.a<Object[], Object>() { // from class: com.mob.tools.b_.h.4
                                @Override // com.mob.tools.utils.ReflectHelper.a
                                public Object a(Object[] objArr5) {
                                    return Integer.valueOf(identityHashCode);
                                }
                            });
                            obj = ReflectHelper.createProxy((Map<String, ReflectHelper.a<Object[], Object>>) hashMap, (Class<?>[]) new Class[]{Class.forName(s.a("033deEdcdjdkdidcdlXgEdkWcdiLdidk9e(dlfedk?cdiKdidkKeTfedifi+ifef)dj"))});
                        } catch (Throwable th4) {
                            MobLog.getInstance().d(th4);
                            obj = null;
                        }
                        if (i2 >= 30) {
                            a3 = a4.a(s.a("032deGdcdjdkdidcdl]g5dkUcdiCdidk'eIdlfedkScdiLdidk$e;hcAded<ej(f%dj") + str5 + s.a("025Nfedk3cdiHdidk6e8fedifiZifef^djfcdj%deZfiEjJdkdjOi"), new Class[]{Class.forName(s.a("032de8dcdjdkdidcdl?gIdk_cdi%didkCe dlfedkJcdi6didk2e=hcVded2ej6f)dj")), Class.forName(s.a("033de?dcdjdkdidcdl@g!dk4cdi>didk@e<dlfedk=cdi+didkTe?fedifi@ifefIdj"))}, new Object[]{DH.SyncMtd.getSystemServiceSafe(s.a("008g9dk3cdi1didkUe")), obj});
                            a4.a(a3.getClass(), a3, s.a("008Ydj'f<ejdifi>if!dj"), new Class[]{Executor.class}, new Object[]{Executors.newSingleThreadExecutor()}, (Object[]) null);
                        } else {
                            a3 = a4.a(s.a("032de8dcdjdkdidcdl4g6dk*cdi[didk7e1dlfedk(cdi(didk6eUhc]dedRej_f+dj") + str5 + s.a("017PfedifiOifef0djfcdj$deIfi)j>dkdjFi"), new Class[]{Class.forName(s.a("032de9dcdjdkdidcdl@gOdkUcdi0didk.eIdlfedk cdiLdidkVe=hc[dedKejEfHdj")), Class.forName(s.a("033de'dcdjdkdidcdlIg'dkYcdi*didk1eAdlfedk2cdi,didkBeVfedifi_ifef]dj")), Looper.class}, new Object[]{DH.SyncMtd.getSystemServiceSafe(s.a("008g3dk]cdi)didkLe")), obj, l.a().c()});
                        }
                        parcel2 = obtain;
                        try {
                            parcel2.writeStrongBinder((IBinder) a3);
                            parcel2.writeInt(0);
                            parcel2.writeString(context.getPackageName());
                            int intValue = ((Integer) a4.a(s.a("033deYdcdjdkdidcdl*g?dk1cdi3didk(eJdleefedk>cdiEdidkKe0hc!dedSej*fSdj") + str5 + s.a("0045el]i@dgff"), s.a("034Afcgjfdegelfdedfceeghegdhdj1fNdedgVf2fiPi6fedkLcdi<didkTeAek+jCdcBdifDfi"), null, -1)).intValue();
                            parcel = obtain2;
                            c = 0;
                            try {
                                iBinder.transact(intValue, parcel2, parcel, 0);
                            } catch (Throwable th5) {
                                th = th5;
                                parcel.recycle();
                                parcel2.recycle();
                                com.mob.tools.a_.d.a(context).b(context);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            parcel = obtain2;
                            parcel.recycle();
                            parcel2.recycle();
                            com.mob.tools.a_.d.a(context).b(context);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        parcel2 = obtain;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    parcel2 = obtain;
                    parcel = obtain2;
                }
            }
            parcel.readException();
            countDownLatch.await(j, TimeUnit.MILLISECONDS);
            Object obj3 = objArr[c];
            parcel.recycle();
            parcel2.recycle();
            com.mob.tools.a_.d.a(context).b(context);
            return obj3;
        } catch (Throwable th9) {
            th = th9;
            parcel = obtain2;
            parcel2 = obtain;
        }
    }
}
