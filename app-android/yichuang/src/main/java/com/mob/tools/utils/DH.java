package com.mob.tools.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.mob.MobSDK;
import com.mob.commons.s;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DH {
    public static final int GPI_STRATEGY_VALIDITY_3_MINUTE = 180000;
    public static final int GPI_STRATEGY_VALIDITY_ALL = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface DHResponder {
        void onResponse(DHResponse dHResponse);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class DHResponse {
        private String A;
        private Object C;
        private ArrayList<HashMap<String, Object>> D;
        private String E;
        private HashMap<String, Object> F;
        private HashMap<String, Object> H;
        private ArrayList<ArrayList<String>> I;
        private String J;
        private HashMap<String, HashMap<String, Long>> K;
        private HashMap<String, Long> L;
        private String M;
        private boolean N;
        private boolean O;
        private boolean P;
        private boolean Q;
        private boolean R;
        private boolean S;
        private boolean T;
        private boolean U;
        private String V;
        private String W;
        private String X;
        private String Y;
        private int Z;
        private boolean a;
        private String aA;
        private int aB;
        private int aC;
        private String aD;
        private int aE;
        private HashMap<String, Object> aG;
        private ArrayList<HashMap<String, Object>> aI;
        private String aJ;
        private String aL;
        private boolean aN;
        private ArrayList<HashMap<String, Object>> aO;
        private boolean aS;
        private ArrayList<HashMap<String, Object>> aT;
        private String aU;
        private String af;
        private String ag;
        private String ah;
        private long ai;
        private String aj;
        private String ak;
        private String al;
        private String am;
        private String an;
        private HashMap<String, Object> ao;
        private ApplicationInfo ap;
        private String as;
        private String at;
        private String au;
        private long av;
        private double aw;
        private int ax;
        private boolean ay;
        private String az;
        private String b;
        private String d;
        private String g;
        private String h;
        private String j;
        private String l;
        private String n;
        private String o;
        private boolean q;
        private String r;
        private String s;
        private String t;
        private String v;
        private ArrayList<HashMap<String, String>> z;
        private LinkedList<String> c = new LinkedList<>();
        private LinkedList<String> e = new LinkedList<>();

        /* renamed from: f, reason: collision with root package name */
        private LinkedList<String> f295f = new LinkedList<>();
        private LinkedList<String> i = new LinkedList<>();
        private LinkedList<String> k = new LinkedList<>();
        private LinkedList<String> m = new LinkedList<>();
        private LinkedList<String> p = new LinkedList<>();
        private LinkedList<String> u = new LinkedList<>();
        private LinkedList<String> w = new LinkedList<>();
        private LinkedList<ArrayList<HashMap<String, String>>> x = new LinkedList<>();
        private LinkedList<ArrayList<HashMap<String, String>>> y = new LinkedList<>();
        private LinkedList<Location> B = new LinkedList<>();
        private LinkedList<Boolean> G = new LinkedList<>();
        private LinkedList<List<ResolveInfo>> aa = new LinkedList<>();
        private LinkedList<ResolveInfo> ab = new LinkedList<>();
        private LinkedList<PackageInfo> ac = new LinkedList<>();
        private LinkedList<PackageInfo> ad = new LinkedList<>();
        private LinkedList<PackageInfo> ae = new LinkedList<>();
        private LinkedList<ApplicationInfo> aq = new LinkedList<>();
        private LinkedList<ApplicationInfo> ar = new LinkedList<>();
        private LinkedList<List> aF = new LinkedList<>();
        private LinkedList<HashMap<String, Object>> aH = new LinkedList<>();
        private LinkedList<String> aK = new LinkedList<>();
        private LinkedList<String> aM = new LinkedList<>();
        private LinkedList<Object> aP = new LinkedList<>();
        private LinkedList<Object> aQ = new LinkedList<>();
        private LinkedList<Object> aR = new LinkedList<>();
        private LinkedList<Long> aV = new LinkedList<>();

        public void a(String str, Object obj) {
            a(str, obj, false);
        }

        public boolean checkDebbing() {
            return this.aS;
        }

        public boolean checkNetworkAvailable() {
            return this.q;
        }

        public boolean checkPad() {
            return this.O;
        }

        public boolean checkUA() {
            return this.R;
        }

        public boolean cx() {
            return this.N;
        }

        public boolean debugable() {
            return this.T;
        }

        public boolean devEnable() {
            return this.Q;
        }

        public ArrayList<HashMap<String, Object>> getACIfo() {
            return this.aT;
        }

        public ApplicationInfo getAInfo() {
            return this.ap;
        }

        public ApplicationInfo getAInfoForPkg(int... iArr) {
            return (ApplicationInfo) a(this.aq, (Object) null, iArr);
        }

        public ApplicationInfo getAInfoForPkgForce(int... iArr) {
            return (ApplicationInfo) a(this.ar, (Object) null, iArr);
        }

        public HashMap<String, Object> getALLD() {
            return this.ao;
        }

        public String getAdvertisingID() {
            return this.A;
        }

        public long getAppLastUpdateTime() {
            return this.ai;
        }

        public String getAppName() {
            return this.v;
        }

        public String getAppNameForPkg(int... iArr) {
            return (String) a(this.w, (Object) null, iArr);
        }

        public String getBaseband() {
            return this.W;
        }

        public long getBdT() {
            return this.av;
        }

        public String getBoardFromSysProperty() {
            return this.X;
        }

        public String getBoardPlatform() {
            return this.Y;
        }

        public String getBssid() {
            return this.d;
        }

        public String getBssidForce(int... iArr) {
            return (String) a(this.e, (Object) null, iArr);
        }

        public String getBtM() {
            return this.at;
        }

        public String getCInfo() {
            return this.al;
        }

        public Object getCLoc() {
            return this.C;
        }

        public HashMap<String, Object> getCPUInfo() {
            return this.H;
        }

        public String getCarrier() {
            return this.h;
        }

        public String getCarrierForce(int... iArr) {
            return (String) a(this.i, "-1", iArr);
        }

        public String getCarrierName() {
            return this.j;
        }

        public String getCarrierNameForce(int... iArr) {
            return (String) a(this.k, (Object) null, iArr);
        }

        public String getCgroup() {
            return this.ak;
        }

        public HashMap<String, Object> getCurrentWifiInfo() {
            return this.F;
        }

        public String getDM() {
            return this.aU;
        }

        public int getDataNtType() {
            return this.Z;
        }

        public String getDetailNetworkTypeForStatic() {
            return this.s;
        }

        public String getDeviceData() {
            return this.ag;
        }

        public String getDeviceDataNotAES() {
            return this.ah;
        }

        public String getDeviceId() {
            return null;
        }

        public String getDeviceKey() {
            return this.t;
        }

        public String getDeviceKeyFromCache(int... iArr) {
            return (String) a(this.u, (Object) null, iArr);
        }

        public String getDeviceName() {
            return this.aj;
        }

        public String getDeviceType() {
            return this.E;
        }

        public String getDrID() {
            return this.as;
        }

        public String getFlavor() {
            return this.V;
        }

        public int getGrammaticalGender() {
            return this.aE;
        }

        public int getHmEPMState() {
            return this.aC;
        }

        public String getHmOsDetailedVer() {
            return this.aA;
        }

        public String getHmOsVer() {
            return this.az;
        }

        public int getHmPMState() {
            return this.aB;
        }

        public ArrayList<HashMap<String, String>> getIA(int... iArr) {
            return (ArrayList) a(this.x, new ArrayList(), iArr);
        }

        public ArrayList<HashMap<String, String>> getIAForce(int... iArr) {
            return (ArrayList) a(this.y, new ArrayList(), iArr);
        }

        public String getIMEI() {
            return null;
        }

        public String getIMSI() {
            return null;
        }

        public String getIPAddress() {
            return this.af;
        }

        public String getInnerAppLanguage() {
            return this.aD;
        }

        public long getLATime(int... iArr) {
            return ((Long) a((LinkedList<long>) this.aV, -1L, iArr)).longValue();
        }

        public Location getLocation(int... iArr) {
            return (Location) a(this.B, (Object) null, iArr);
        }

        public String getMIUIVersion() {
            return this.M;
        }

        public String getMbcdi() {
            return this.aL;
        }

        public String getMbcdiForce(int... iArr) {
            return (String) a(this.aM, (Object) null, iArr);
        }

        public String getMcdi() {
            return this.aJ;
        }

        public String getMcdiForce(int... iArr) {
            return (String) a(this.aK, (Object) null, iArr);
        }

        public HashMap<String, Long> getMemoryInfo() {
            return this.L;
        }

        public ArrayList<HashMap<String, Object>> getMnbclfo() {
            return this.aO;
        }

        public Object getMpfo(int... iArr) {
            return a(this.aP, (Object) null, iArr);
        }

        public Object getMpfof(int... iArr) {
            return a(this.aQ, (Object) null, iArr);
        }

        public Object getMpfos(int... iArr) {
            return a(this.aR, (Object) null, iArr);
        }

        public HashMap<String, Object> getMwfo() {
            return this.aG;
        }

        public HashMap<String, Object> getMwfoForce(int... iArr) {
            return (HashMap) a(this.aH, (Object) null, iArr);
        }

        public ArrayList<HashMap<String, Object>> getMwlfo() {
            return this.aI;
        }

        public ArrayList<HashMap<String, Object>> getNeighboringCellInfo() {
            return this.D;
        }

        public String getNetworkType() {
            return this.n;
        }

        public String getNetworkTypeForStatic() {
            return this.r;
        }

        public String getNetworkTypeForce(int... iArr) {
            return (String) a(this.p, s.a("004eAdk>ef"), iArr);
        }

        public String getNetworkTypeNew() {
            return this.o;
        }

        public String getOD() {
            return this.am;
        }

        public String getODH() {
            return this.an;
        }

        public PackageInfo getPInfo(int... iArr) {
            return (PackageInfo) a(this.ac, (Object) null, iArr);
        }

        public PackageInfo getPInfoForce(int... iArr) {
            return (PackageInfo) a(this.ad, (Object) null, iArr);
        }

        public PackageInfo getPInfoStrategy(int... iArr) {
            return (PackageInfo) a(this.ae, (Object) null, iArr);
        }

        public List getPosCommForce(int... iArr) {
            return (List) a(this.aF, (Object) null, iArr);
        }

        public String getQemuKernel() {
            return this.J;
        }

        public ArrayList<HashMap<String, String>> getSA() {
            return this.z;
        }

        public String getSSID() {
            return this.b;
        }

        public String getSSIDForce(int... iArr) {
            return (String) a(this.c, (Object) null, iArr);
        }

        public double getScreenInch() {
            return this.aw;
        }

        public int getScreenPpi() {
            return this.ax;
        }

        public String getScreenSize() {
            return this.g;
        }

        public boolean getSdcardState() {
            return false;
        }

        public String getSerialno() {
            return null;
        }

        public String getSignMD5() {
            return this.l;
        }

        public String getSignMD5ForPkg(int... iArr) {
            return (String) a(this.m, (Object) null, iArr);
        }

        public String getSimSerialNumber() {
            return null;
        }

        public HashMap<String, HashMap<String, Long>> getSizeInfo() {
            return this.K;
        }

        public String getSystemProperties(int... iArr) {
            return (String) a(this.f295f, (Object) null, iArr);
        }

        public ArrayList<ArrayList<String>> getTTYDriversInfo() {
            return this.I;
        }

        public Activity getTopActivity() {
            return null;
        }

        public String getUpM() {
            return this.au;
        }

        public boolean isHmOs() {
            return this.ay;
        }

        public boolean isMwpy() {
            return this.aN;
        }

        public boolean isPackageInstalled(int... iArr) {
            return ((Boolean) a(this.G, Boolean.FALSE, iArr)).booleanValue();
        }

        public boolean isRooted() {
            return this.a;
        }

        public boolean isWifiProxy() {
            return this.U;
        }

        public String[] queryIMEI() {
            return null;
        }

        public String[] queryIMSI() {
            return null;
        }

        public List<ResolveInfo> queryIntentServices(int... iArr) {
            return (List) a(this.aa, (Object) null, iArr);
        }

        public ResolveInfo resolveActivity(int... iArr) {
            return (ResolveInfo) a(this.ab, (Object) null, iArr);
        }

        public boolean usbEnable() {
            return this.P;
        }

        public boolean vpn() {
            return this.S;
        }

        public void a(String str, Object obj, boolean z) {
            if ("gmpfo".equals(str)) {
                LinkedList<Object> linkedList = this.aP;
                if (z) {
                    obj = null;
                }
                linkedList.add(obj);
                return;
            }
            if ("gmpfofce".equals(str)) {
                LinkedList<Object> linkedList2 = this.aQ;
                if (z) {
                    obj = null;
                }
                linkedList2.add(obj);
                return;
            }
            if ("getMpfos".equals(str)) {
                LinkedList<Object> linkedList3 = this.aR;
                if (z) {
                    obj = null;
                }
                linkedList3.add(obj);
                return;
            }
            boolean z2 = false;
            z2 = false;
            if ("cird".equals(str)) {
                this.a = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gsimt".equals(str)) {
                this.b = z ? null : (String) obj;
                return;
            }
            if ("gsimtfce".equals(str)) {
                this.c.add(z ? null : (String) obj);
                return;
            }
            if ("gbsi".equals(str)) {
                this.d = z ? null : (String) obj;
                return;
            }
            if ("gbsifce".equals(str)) {
                this.e.add(z ? null : (String) obj);
                return;
            }
            if ("gstmpts".equals(str)) {
                this.f295f.add(z ? null : (String) obj);
                return;
            }
            if ("gscsz".equals(str)) {
                this.g = z ? null : (String) obj;
                return;
            }
            if ("gcrie".equals(str)) {
                this.h = z ? null : (String) obj;
                return;
            }
            if ("gcriefce".equals(str)) {
                this.i.add(z ? null : (String) obj);
                return;
            }
            if ("gcrnm".equals(str)) {
                this.j = z ? null : (String) obj;
                return;
            }
            if ("gcrnmfce".equals(str)) {
                this.k.add(z ? null : (String) obj);
                return;
            }
            if ("gsnmd".equals(str)) {
                this.l = z ? null : (String) obj;
                return;
            }
            if ("gsnmdfp".equals(str)) {
                this.m.add(z ? null : (String) obj);
                return;
            }
            if ("gneyp".equals(str)) {
                this.n = z ? null : (String) obj;
                return;
            }
            if ("gneypnw".equals(str)) {
                this.o = z ? null : (String) obj;
                return;
            }
            if ("gneypfce".equals(str)) {
                this.p.add(z ? null : (String) obj);
                return;
            }
            if ("cknavbl".equals(str)) {
                this.q = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gnktpfs".equals(str)) {
                this.r = z ? null : (String) obj;
                return;
            }
            if ("gdtlnktpfs".equals(str)) {
                this.s = z ? null : (String) obj;
                return;
            }
            if ("gdvk".equals(str)) {
                this.t = z ? null : (String) obj;
                return;
            }
            if ("gdvkfc".equals(str)) {
                this.u.add(z ? null : (String) obj);
                return;
            }
            if ("gpnmmt".equals(str)) {
                this.v = z ? null : (String) obj;
                return;
            }
            if ("gpnmfp".equals(str)) {
                this.w.add(z ? null : (String) obj);
                return;
            }
            if ("gia".equals(str)) {
                this.x.add(z ? null : (ArrayList) obj);
                return;
            }
            if ("giafce".equals(str)) {
                this.y.add(z ? null : (ArrayList) obj);
                return;
            }
            if ("gsl".equals(str)) {
                this.z = z ? null : (ArrayList) obj;
                return;
            }
            if ("gavti".equals(str)) {
                this.A = z ? null : (String) obj;
                return;
            }
            if ("glctn".equals(str)) {
                this.B.add(z ? null : (Location) obj);
                return;
            }
            if ("gtecloc".equals(str)) {
                if (z) {
                    obj = null;
                }
                this.C = obj;
                return;
            }
            if ("gnbclin".equals(str)) {
                this.D = z ? null : (ArrayList) obj;
                return;
            }
            if ("gdvtp".equals(str)) {
                this.E = z ? null : (String) obj;
                return;
            }
            if ("wmcwi".equals(str)) {
                this.F = z ? null : (HashMap) obj;
                return;
            }
            if ("ipgist".equals(str)) {
                this.G.add(Boolean.valueOf(z ? false : ((Boolean) obj).booleanValue()));
                return;
            }
            if ("gcuin".equals(str)) {
                this.H = z ? null : (HashMap) obj;
                return;
            }
            if ("gtydvin".equals(str)) {
                this.I = z ? null : (ArrayList) obj;
                return;
            }
            if ("gqmkn".equals(str)) {
                this.J = z ? null : (String) obj;
                return;
            }
            if ("gszin".equals(str)) {
                this.K = z ? null : (HashMap) obj;
                return;
            }
            if ("gmrin".equals(str)) {
                this.L = z ? null : (HashMap) obj;
                return;
            }
            if ("gmivsn".equals(str)) {
                this.M = z ? null : (String) obj;
                return;
            }
            if ("cx".equals(str)) {
                this.N = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ckpd".equals(str)) {
                this.O = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ubenbl".equals(str)) {
                this.P = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("dvenbl".equals(str)) {
                this.Q = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("ckua".equals(str)) {
                this.R = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("vnmt".equals(str)) {
                this.S = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("degb".equals(str)) {
                this.T = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("iwpxy".equals(str)) {
                this.U = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gflv".equals(str)) {
                this.V = z ? null : (String) obj;
                return;
            }
            if ("gbsbd".equals(str)) {
                this.W = z ? null : (String) obj;
                return;
            }
            if ("gbfspy".equals(str)) {
                this.X = z ? null : (String) obj;
                return;
            }
            if ("gbplfo".equals(str)) {
                this.Y = z ? null : (String) obj;
                return;
            }
            if ("gdntp".equals(str)) {
                this.Z = z ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("qritsvc".equals(str)) {
                this.aa.add(z ? null : (List) obj);
                return;
            }
            if ("rsaciy".equals(str)) {
                this.ab.add(z ? null : (ResolveInfo) obj);
                return;
            }
            if ("gpgif".equals(str)) {
                this.ac.add(z ? null : (PackageInfo) obj);
                return;
            }
            if ("gpgiffcin".equals(str)) {
                this.ad.add(z ? null : (PackageInfo) obj);
                return;
            }
            if ("gpgifstrg".equals(str)) {
                this.ae.add(z ? null : (PackageInfo) obj);
                return;
            }
            if ("giads".equals(str)) {
                this.af = z ? null : (String) obj;
                return;
            }
            if ("gdvda".equals(str)) {
                this.ag = z ? null : (String) obj;
                return;
            }
            if ("gdvdtnas".equals(str)) {
                this.ah = z ? null : (String) obj;
                return;
            }
            if ("galtut".equals(str)) {
                this.ai = z ? 0L : ((Long) obj).longValue();
                return;
            }
            if ("gdvme".equals(str)) {
                this.aj = z ? null : (String) obj;
                return;
            }
            if ("gcrup".equals(str)) {
                this.ak = z ? null : (String) obj;
                return;
            }
            if ("gcifm".equals(str)) {
                this.al = z ? null : (String) obj;
                return;
            }
            if ("godm".equals(str)) {
                this.am = z ? null : (String) obj;
                return;
            }
            if ("godhm".equals(str)) {
                this.an = z ? null : (String) obj;
                return;
            }
            if ("galdm".equals(str)) {
                this.ao = z ? null : (HashMap) obj;
                return;
            }
            if ("gtaif".equals(str)) {
                this.ap = z ? null : (ApplicationInfo) obj;
                return;
            }
            if ("gtaifprm".equals(str)) {
                this.aq.add(z ? null : (ApplicationInfo) obj);
                return;
            }
            if ("gtaifprmfce".equals(str)) {
                this.ar.add(z ? null : (ApplicationInfo) obj);
                return;
            }
            if ("gtbdt".equals(str)) {
                this.av = z ? 0L : ((Long) obj).longValue();
                return;
            }
            if ("gtscnin".equals(str)) {
                this.aw = z ? 0.0d : ((Double) obj).doubleValue();
                return;
            }
            if ("gtscnppi".equals(str)) {
                this.ax = z ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("ishmos".equals(str)) {
                this.ay = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gthmosv".equals(str)) {
                this.az = z ? null : (String) obj;
                return;
            }
            if ("gthmosdtlv".equals(str)) {
                this.aA = z ? null : (String) obj;
                return;
            }
            if ("gthmpmst".equals(str)) {
                this.aB = z ? -1 : ((Integer) obj).intValue();
                return;
            }
            if ("gthmepmst".equals(str)) {
                this.aC = z ? -1 : ((Integer) obj).intValue();
                return;
            }
            if ("gtinnerlangmt".equals(str)) {
                this.aD = z ? null : (String) obj;
                return;
            }
            if ("gtgramgendt".equals(str)) {
                this.aE = z ? 0 : ((Integer) obj).intValue();
                return;
            }
            if ("gtelcmefce".equals(str)) {
                this.aF.add(z ? null : (List) obj);
                return;
            }
            if ("gtmwfo".equals(str)) {
                this.aG = z ? null : (HashMap) obj;
                return;
            }
            if ("wmcwifce".equals(str)) {
                this.aH.add(z ? null : (HashMap) obj);
                return;
            }
            if ("gtaifok".equals(str)) {
                this.aI = z ? null : (ArrayList) obj;
                return;
            }
            if ("gtmcdi".equals(str)) {
                this.aJ = z ? null : (String) obj;
                return;
            }
            if ("gtmcdifce".equals(str)) {
                this.aK.add(z ? null : (String) obj);
                return;
            }
            if ("gtmbcdi".equals(str)) {
                this.aL = z ? null : (String) obj;
                return;
            }
            if ("gtmbcdifce".equals(str)) {
                this.aM.add(z ? null : (String) obj);
                return;
            }
            if ("miwpy".equals(str)) {
                this.aN = z ? false : ((Boolean) obj).booleanValue();
                return;
            }
            if ("gtmnbclfo".equals(str)) {
                this.aO = z ? null : (ArrayList) obj;
                return;
            }
            if ("ctedebbing".equals(str)) {
                if (!z && ((Boolean) obj).booleanValue()) {
                    z2 = true;
                }
                this.aS = z2;
                return;
            }
            if ("gteacifo".equals(str)) {
                this.aT = z ? null : (ArrayList) obj;
                return;
            }
            if ("gtdm".equals(str)) {
                this.aU = z ? null : (String) obj;
                return;
            }
            if ("gtlstactme".equals(str)) {
                this.aV.add(Long.valueOf(z ? -1L : ((Long) obj).longValue()));
                return;
            }
            throw new Throwable("Unknown name to set: " + str + ", value: " + obj);
        }

        private static <T> T a(LinkedList<T> linkedList, T t, int... iArr) {
            if (linkedList != null) {
                try {
                    if (iArr.length == 0) {
                        return linkedList.get(0);
                    }
                    if (iArr[0] < linkedList.size()) {
                        return linkedList.get(iArr[0]);
                    }
                    MobLog.getInstance().w("WARNING: " + iArr[0] + " out of bound, size: " + linkedList.size());
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return t;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class RequestBuilder {
        private final Context a;
        private final LinkedList<a> b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class a {
            public final String a;
            public final Object[] b;

            private a(String str, Object... objArr) {
                this.a = str;
                this.b = objArr;
            }
        }

        public RequestBuilder checkDebbing() {
            this.b.add(new a("ctedebbing", new Object[0]));
            return this;
        }

        public RequestBuilder checkNetworkAvailable() {
            this.b.add(new a("cknavbl", new Object[0]));
            return this;
        }

        public RequestBuilder checkPad() {
            this.b.add(new a("ckpd", new Object[0]));
            return this;
        }

        public RequestBuilder checkUA() {
            this.b.add(new a("ckua", new Object[0]));
            return this;
        }

        public RequestBuilder cx() {
            this.b.add(new a("cx", new Object[0]));
            return this;
        }

        public RequestBuilder debugable() {
            this.b.add(new a("degb", new Object[0]));
            return this;
        }

        public RequestBuilder devEnable() {
            this.b.add(new a("dvenbl", new Object[0]));
            return this;
        }

        public RequestBuilder getACIfo() {
            this.b.add(new a("gteacifo", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfo() {
            this.b.add(new a("gtaif", new Object[0]));
            return this;
        }

        public RequestBuilder getAInfoForPkg(String str, int i) {
            this.b.add(new a("gtaifprm", new Object[]{str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getAInfoForPkgForce(boolean z, String str, int i) {
            this.b.add(new a("gtaifprmfce", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getALLD() {
            this.b.add(new a("galdm", new Object[0]));
            return this;
        }

        public RequestBuilder getAdvertisingID() {
            this.b.add(new a("gavti", new Object[0]));
            return this;
        }

        public RequestBuilder getAppLastUpdateTime() {
            this.b.add(new a("galtut", new Object[0]));
            return this;
        }

        public RequestBuilder getAppName() {
            this.b.add(new a("gpnmmt", new Object[0]));
            return this;
        }

        public RequestBuilder getAppNameForPkg(String str) {
            this.b.add(new a("gpnmfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getBaseband() {
            this.b.add(new a("gbsbd", new Object[0]));
            return this;
        }

        public RequestBuilder getBdT() {
            this.b.add(new a("gtbdt", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardFromSysProperty() {
            this.b.add(new a("gbfspy", new Object[0]));
            return this;
        }

        public RequestBuilder getBoardPlatform() {
            this.b.add(new a("gbplfo", new Object[0]));
            return this;
        }

        public RequestBuilder getBssid() {
            this.b.add(new a("gbsi", new Object[0]));
            return this;
        }

        public RequestBuilder getBssidForce(boolean z) {
            this.b.add(new a("gbsifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getBtM() {
            return this;
        }

        public RequestBuilder getCInfo() {
            this.b.add(new a("gcifm", new Object[0]));
            return this;
        }

        public RequestBuilder getCLoc() {
            this.b.add(new a("gtecloc", new Object[0]));
            return this;
        }

        public RequestBuilder getCPUInfo() {
            this.b.add(new a("gcuin", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrier() {
            this.b.add(new a("gcrie", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierForce(boolean z) {
            this.b.add(new a("gcriefce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getCarrierName() {
            this.b.add(new a("gcrnm", new Object[0]));
            return this;
        }

        public RequestBuilder getCarrierNameForce(boolean z) {
            this.b.add(new a("gcrnmfce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getCgroup() {
            this.b.add(new a("gcrup", new Object[0]));
            return this;
        }

        public RequestBuilder getCurrentWifiInfo() {
            this.b.add(new a("wmcwi", new Object[0]));
            return this;
        }

        public RequestBuilder getDM(boolean z) {
            this.b.add(new a("gtdm", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getDataNtType() {
            this.b.add(new a("gdntp", new Object[0]));
            return this;
        }

        public RequestBuilder getDetailNetworkTypeForStatic() {
            this.b.add(new a("gdtlnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceData() {
            this.b.add(new a("gdvda", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceDataNotAES() {
            this.b.add(new a("gdvdtnas", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceId() {
            return this;
        }

        public RequestBuilder getDeviceKey() {
            this.b.add(new a("gdvk", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceKeyFromCache(boolean z) {
            this.b.add(new a("gdvkfc", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getDeviceName() {
            this.b.add(new a("gdvme", new Object[0]));
            return this;
        }

        public RequestBuilder getDeviceType() {
            this.b.add(new a("gdvtp", new Object[0]));
            return this;
        }

        public RequestBuilder getDrID() {
            return this;
        }

        public RequestBuilder getFlavor() {
            this.b.add(new a("gflv", new Object[0]));
            return this;
        }

        public RequestBuilder getGrammaticalGender() {
            this.b.add(new a("gtgramgendt", new Object[0]));
            return this;
        }

        public RequestBuilder getHmEPMState() {
            this.b.add(new a("gthmepmst", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsDetailedVer() {
            this.b.add(new a("gthmosdtlv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmOsVer() {
            this.b.add(new a("gthmosv", new Object[0]));
            return this;
        }

        public RequestBuilder getHmPMState() {
            this.b.add(new a("gthmpmst", new Object[0]));
            return this;
        }

        public RequestBuilder getIA(boolean z) {
            this.b.add(new a("gia", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getIAForce(boolean z, boolean z2) {
            this.b.add(new a("giafce", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)}));
            return this;
        }

        public RequestBuilder getIMEI() {
            return this;
        }

        public RequestBuilder getIMSI() {
            return this;
        }

        public RequestBuilder getIPAddress() {
            this.b.add(new a("giads", new Object[0]));
            return this;
        }

        public RequestBuilder getInnerAppLanguage() {
            this.b.add(new a("gtinnerlangmt", new Object[0]));
            return this;
        }

        public RequestBuilder getLATime(String str) {
            this.b.add(new a("gtlstactme", new Object[]{str}));
            return this;
        }

        public RequestBuilder getLocation(int i, int i2, boolean z) {
            this.b.add(new a("glctn", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getMIUIVersion() {
            this.b.add(new a("gmivsn", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdi() {
            this.b.add(new a("gtmbcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMbcdiForce(boolean z) {
            this.b.add(new a("gtmbcdifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getMcdi() {
            this.b.add(new a("gtmcdi", new Object[0]));
            return this;
        }

        public RequestBuilder getMcdiForce(boolean z) {
            this.b.add(new a("gtmcdifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getMemoryInfo() {
            this.b.add(new a("gmrin", new Object[0]));
            return this;
        }

        public RequestBuilder getMnbclfo() {
            this.b.add(new a("gtmnbclfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMpfo(String str, int i) {
            this.b.add(new a("gmpfo", new Object[]{str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getMpfof(boolean z, String str, int i) {
            this.b.add(new a("gmpfofce", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getMpfos(int i, String str, int i2) {
            this.b.add(new a("getMpfos", new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2)}));
            return this;
        }

        public RequestBuilder getMwfo() {
            this.b.add(new a("gtmwfo", new Object[0]));
            return this;
        }

        public RequestBuilder getMwfoForce(boolean z) {
            this.b.add(new a("wmcwifce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getMwlfo() {
            this.b.add(new a("gtaifok", new Object[0]));
            return this;
        }

        public RequestBuilder getNeighboringCellInfo() {
            this.b.add(new a("gnbclin", new Object[0]));
            return this;
        }

        @Deprecated
        public RequestBuilder getNetworkType() {
            this.b.add(new a("gneyp", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForStatic() {
            this.b.add(new a("gnktpfs", new Object[0]));
            return this;
        }

        public RequestBuilder getNetworkTypeForce(boolean z) {
            this.b.add(new a("gneypfce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getNetworkTypeNew() {
            this.b.add(new a("gneypnw", new Object[0]));
            return this;
        }

        public RequestBuilder getOD() {
            this.b.add(new a("godm", new Object[0]));
            return this;
        }

        public RequestBuilder getODH() {
            this.b.add(new a("godhm", new Object[0]));
            return this;
        }

        public RequestBuilder getPInfo(String str, int i) {
            this.b.add(new a("gpgif", new Object[]{str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getPInfoForce(boolean z, String str, int i) {
            this.b.add(new a("gpgiffcin", new Object[]{Boolean.valueOf(z), str, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder getPInfoStrategy(int i, String str, int i2) {
            this.b.add(new a("gpgifstrg", new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2)}));
            return this;
        }

        public RequestBuilder getPosCommForce(int i, int i2, boolean z, boolean z2) {
            this.b.add(new a("gtelcmefce", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)}));
            return this;
        }

        public RequestBuilder getQemuKernel() {
            this.b.add(new a("gqmkn", new Object[0]));
            return this;
        }

        public RequestBuilder getSA() {
            this.b.add(new a("gsl", new Object[0]));
            return this;
        }

        public RequestBuilder getSSID() {
            this.b.add(new a("gsimt", new Object[0]));
            return this;
        }

        public RequestBuilder getSSIDForce(boolean z) {
            this.b.add(new a("gsimtfce", new Object[]{Boolean.valueOf(z)}));
            return this;
        }

        public RequestBuilder getScreenInch() {
            this.b.add(new a("gtscnin", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenPpi() {
            this.b.add(new a("gtscnppi", new Object[0]));
            return this;
        }

        public RequestBuilder getScreenSize() {
            this.b.add(new a("gscsz", new Object[0]));
            return this;
        }

        public RequestBuilder getSdcardState() {
            return this;
        }

        public RequestBuilder getSerialno() {
            return this;
        }

        public RequestBuilder getSignMD5() {
            this.b.add(new a("gsnmd", new Object[0]));
            return this;
        }

        public RequestBuilder getSignMD5ForPkg(String str) {
            this.b.add(new a("gsnmdfp", new Object[]{str}));
            return this;
        }

        public RequestBuilder getSimSerialNumber() {
            return this;
        }

        public RequestBuilder getSizeInfo() {
            this.b.add(new a("gszin", new Object[0]));
            return this;
        }

        public RequestBuilder getSystemProperties(String str) {
            this.b.add(new a("gstmpts", new Object[]{str}));
            return this;
        }

        public RequestBuilder getTTYDriversInfo() {
            this.b.add(new a("gtydvin", new Object[0]));
            return this;
        }

        public RequestBuilder getTopActivity() {
            return this;
        }

        public RequestBuilder getUpM() {
            return this;
        }

        public RequestBuilder isHmOs() {
            this.b.add(new a("ishmos", new Object[0]));
            return this;
        }

        public RequestBuilder isMwpy() {
            this.b.add(new a("miwpy", new Object[0]));
            return this;
        }

        public RequestBuilder isPackageInstalled(String str) {
            this.b.add(new a("ipgist", new Object[]{str}));
            return this;
        }

        public RequestBuilder isRooted() {
            this.b.add(new a("cird", new Object[0]));
            return this;
        }

        public RequestBuilder isWifiProxy() {
            this.b.add(new a("iwpxy", new Object[0]));
            return this;
        }

        public RequestBuilder queryIMEI() {
            return this;
        }

        public RequestBuilder queryIMSI() {
            return this;
        }

        public RequestBuilder queryIntentServices(Intent intent, int i) {
            this.b.add(new a("qritsvc", new Object[]{intent, Integer.valueOf(i)}));
            return this;
        }

        public void request(final DHResponder dHResponder) {
            try {
                boolean z = Looper.getMainLooper() == Looper.myLooper();
                final Boolean bool = com.mob.tools.c_.a.b.get();
                final Boolean bool2 = com.mob.tools.c_.a.c.get();
                final boolean z2 = z;
                Runnable runnable = new Runnable() { // from class: com.mob.tools.utils.DH.RequestBuilder.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.mob.tools.c_.a.a.set(Boolean.TRUE);
                            com.mob.tools.c_.a.b.set(bool);
                            com.mob.tools.c_.a.c.set(bool2);
                            final DHResponse a2 = RequestBuilder.this.a();
                            DHResponder dHResponder2 = dHResponder;
                            if (dHResponder2 != null) {
                                if (z2) {
                                    UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: com.mob.tools.utils.DH.RequestBuilder.1.1
                                        @Override // android.os.Handler.Callback
                                        public boolean handleMessage(Message message) {
                                            try {
                                                dHResponder.onResponse(a2);
                                            } catch (Throwable th) {
                                                MobLog.getInstance().d(th, "Error from caller", new Object[0]);
                                            }
                                            return false;
                                        }
                                    });
                                } else {
                                    try {
                                        dHResponder2.onResponse(a2);
                                    } catch (Throwable th) {
                                        MobLog.getInstance().d(th, "Error from caller", new Object[0]);
                                    }
                                }
                            }
                            ThreadLocal<Boolean> threadLocal = com.mob.tools.c_.a.a;
                            Boolean bool3 = Boolean.FALSE;
                            threadLocal.set(bool3);
                            com.mob.tools.c_.a.b.set(bool3);
                            com.mob.tools.c_.a.c.set(bool3);
                        } catch (Throwable th2) {
                            MobLog.getInstance().d(th2);
                            RequestBuilder.this.a(dHResponder);
                        }
                    }
                };
                if (z) {
                    z.g.execute(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                if (dHResponder != null) {
                    a(dHResponder);
                }
            }
        }

        public RequestBuilder resolveActivity(Intent intent, int i) {
            this.b.add(new a("rsaciy", new Object[]{intent, Integer.valueOf(i)}));
            return this;
        }

        public RequestBuilder usbEnable() {
            this.b.add(new a("ubenbl", new Object[0]));
            return this;
        }

        public RequestBuilder vpn() {
            this.b.add(new a("vnmt", new Object[0]));
            return this;
        }

        private RequestBuilder(Context context) {
            this.b = new LinkedList<>();
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(DHResponder dHResponder) {
            if (dHResponder != null) {
                try {
                    dHResponder.onResponse(new DHResponse());
                } catch (Throwable th) {
                    MobLog.getInstance().d(th, "Error from caller", new Object[0]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DHResponse a() {
            DHResponse dHResponse = new DHResponse();
            for (int i = 0; i < this.b.size(); i++) {
                a aVar = this.b.get(i);
                try {
                    String str = aVar.a;
                    dHResponse.a(str, a(str, aVar.b));
                } catch (Throwable th) {
                    try {
                        MobLog.getInstance().d(th);
                        dHResponse.a(aVar.a, (Object) null, true);
                    } catch (Throwable th2) {
                        MobLog.getInstance().d(th2);
                    }
                }
            }
            return dHResponse;
        }

        private Object a(String str, Object[] objArr) {
            if ("gmpfo".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return com.mob.tools.b_.c.a(this.a).d().b(false, 0, (String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gmpfofce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return com.mob.tools.b_.c.a(this.a).d().b(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("getMpfos".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return com.mob.tools.b_.c.a(this.a).d().b(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("cird".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().a());
            }
            if ("gsimt".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().a(false);
            }
            if ("gsimtfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gbsi".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().b(false);
            }
            if ("gbsifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().b(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gstmpts".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().a((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gscsz".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().C();
            }
            if ("gcrie".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().c(false);
            }
            if ("gcriefce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().c(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcrnm".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().d(false);
            }
            if ("gcrnmfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().d(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gsnmd".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().S();
            }
            if ("gsnmdfp".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().c((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gneyp".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().f(false);
            }
            if ("gneypnw".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().D();
            }
            if ("gneypfce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().f(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("cknavbl".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().G());
            }
            if ("gnktpfs".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().E();
            }
            if ("gdtlnktpfs".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().F();
            }
            if ("gdvk".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().Q();
            }
            if ("gdvkfc".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().g(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpnmmt".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().U();
            }
            if ("gpnmfp".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().d((String) objArr[0]);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gia".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), false);
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("giafce".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), ((Boolean) objArr[1]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gsl".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().P();
            }
            if ("gscpt".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().R();
            }
            if ("gavti".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().j();
            }
            if ("glctn".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtecloc".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().p();
            }
            if ("gnbclin".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().q();
            }
            if ("gdvtp".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().o();
            }
            if ("wmcwi".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().r();
            }
            if ("ipgist".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().b((String) objArr[0]));
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gcuin".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().w();
            }
            if ("gtydvin".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().x();
            }
            if ("gqmkn".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().y();
            }
            if ("gszin".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().z();
            }
            if ("gmrin".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().A();
            }
            if ("gmivsn".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().k();
            }
            if ("cx".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().b());
            }
            if ("ckpd".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().c());
            }
            if ("ubenbl".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().h());
            }
            if ("dvenbl".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().g());
            }
            if ("ckua".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().f());
            }
            if ("vnmt".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().e());
            }
            if ("degb".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().d());
            }
            if ("iwpxy".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().i());
            }
            if ("gflv".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().J();
            }
            if ("gbsbd".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().K();
            }
            if ("gbfspy".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().L();
            }
            if ("gbplfo".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().M();
            }
            if ("gdntp".equals(str)) {
                return Integer.valueOf(com.mob.tools.b_.c.a(this.a).d().H());
            }
            if ("qritsvc".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return com.mob.tools.b_.c.a(this.a).d().a((Intent) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("rsaciy".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return com.mob.tools.b_.c.a(this.a).d().b((Intent) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgif".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return com.mob.tools.b_.c.a(this.a).d().a(false, 0, (String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgiffcin".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), 0, (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gpgifstrg".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return com.mob.tools.b_.c.a(this.a).d().a(false, ((Integer) objArr[0]).intValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("giads".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().N();
            }
            if ("gdvda".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ab();
            }
            if ("gdvdtnas".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ac();
            }
            if ("galtut".equals(str)) {
                return Long.valueOf(com.mob.tools.b_.c.a(this.a).d().ad());
            }
            if ("gdvme".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ae();
            }
            if ("gcrup".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().af();
            }
            if ("gcifm".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ag();
            }
            if ("godm".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ah();
            }
            if ("godhm".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ai();
            }
            if ("galdm".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().aj();
            }
            if ("gtaif".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ak();
            }
            if ("gtaifprm".equals(str)) {
                if (objArr != null && objArr.length == 2) {
                    return com.mob.tools.b_.c.a(this.a).d().a((String) objArr[0], ((Integer) objArr[1]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtaifprmfce".equals(str)) {
                if (objArr != null && objArr.length == 3) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue(), (String) objArr[1], ((Integer) objArr[2]).intValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtbdt".equals(str)) {
                return Long.valueOf(com.mob.tools.b_.c.a(this.a).d().am());
            }
            if ("gtscnin".equals(str)) {
                return Double.valueOf(com.mob.tools.b_.c.a(this.a).d().an());
            }
            if ("gtscnppi".equals(str)) {
                return Integer.valueOf(com.mob.tools.b_.c.a(this.a).d().ao());
            }
            if ("ishmos".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().ap());
            }
            if ("gthmosv".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().aq();
            }
            if ("gthmosdtlv".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ar();
            }
            if ("gthmpmst".equals(str)) {
                return Integer.valueOf(com.mob.tools.b_.c.a(this.a).d().as());
            }
            if ("gthmepmst".equals(str)) {
                return Integer.valueOf(com.mob.tools.b_.c.a(this.a).d().at());
            }
            if ("gtinnerlangmt".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().au();
            }
            if ("gtgramgendt".equals(str)) {
                return Integer.valueOf(com.mob.tools.b_.c.a(this.a).d().av());
            }
            if ("gtelcmefce".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Boolean) objArr[2]).booleanValue(), ((Boolean) objArr[3]).booleanValue());
            }
            if ("gtmwfo".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().e(false);
            }
            if ("wmcwifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().e(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtaifok".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().al();
            }
            if ("gtmcdi".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().a(false);
            }
            if ("gtmcdifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().a(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("gtmbcdi".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().b(false);
            }
            if ("gtmbcdifce".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().b(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if ("miwpy".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().i());
            }
            if ("gtmnbclfo".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().q();
            }
            if ("ctedebbing".equals(str)) {
                return Boolean.valueOf(com.mob.tools.b_.c.a(this.a).d().aw());
            }
            if ("gteacifo".equals(str)) {
                return com.mob.tools.b_.c.a(this.a).d().ax();
            }
            if ("gtdm".equals(str)) {
                if (objArr != null && objArr.length == 1) {
                    return com.mob.tools.b_.c.a(this.a).d().h(((Boolean) objArr[0]).booleanValue());
                }
                throw new Throwable("params illegal: " + objArr);
            }
            if (!"gtlstactme".equals(str)) {
                return null;
            }
            if (objArr != null && objArr.length == 1) {
                return Long.valueOf(com.mob.tools.b_.c.a(this.a).d().f((String) objArr[0]));
            }
            throw new Throwable("params illegal: " + objArr);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class SyncMtd {
        public static String Base64AES(String str, String str2) {
            return Data.Base64AES(str, str2);
        }

        public static boolean checkPermission(String str) {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().e(str);
        }

        public static Object currentActivityThread() {
            return v.b();
        }

        public static String getAppLanguage() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().B();
        }

        public static int getAppVersion() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().V();
        }

        public static String getAppVersionName() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().W();
        }

        public static Context getApplication() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().aa();
        }

        public static String getBrand() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().n();
        }

        public static String getCurrentProcessName() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().Y();
        }

        public static String getManufacturer() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().m();
        }

        public static String getModel() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().l();
        }

        public static String getOSCountry() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().v();
        }

        public static String getOSLanguage() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().u();
        }

        public static int getOSVersionInt() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().s();
        }

        public static String getOSVersionName() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().t();
        }

        public static String getPackageName() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().T();
        }

        public static int getPlatformCode() {
            return 1;
        }

        public static String getSandboxPath() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().R();
        }

        public static String getSystemProperties(String str) {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().a(str);
        }

        public static Object getSystemServiceSafe(String str) {
            return v.d(str);
        }

        public static String getTimezone() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().I();
        }

        public static void hideSoftInput(View view) {
            v.a(view);
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object... objArr) {
            return (T) ReflectHelper.invokeInstanceMethodNoThrow(obj, str, null, objArr);
        }

        public static boolean isInMainProcess() {
            return com.mob.tools.b_.c.a(MobSDK.getContext()).d().X();
        }

        public static void showSoftInput(View view) {
            v.b(view);
        }

        public static <T> T invokeInstanceMethod(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
            try {
                return (T) ReflectHelper.invokeInstanceMethod(obj, str, objArr, clsArr);
            } catch (Throwable th) {
                if (th instanceof InvocationTargetException) {
                    String name = th.getClass().getName();
                    String message = th.getMessage();
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        name = cause.getClass().getName();
                        message = cause.getMessage();
                    }
                    MobLog.getInstance().d("Exception: " + name + ": " + message, new Object[0]);
                    return null;
                }
                if (th instanceof PackageManager.NameNotFoundException) {
                    MobLog.getInstance().d("Exception: " + th.getClass().getName() + ": " + th.getMessage(), new Object[0]);
                    return null;
                }
                MobLog.getInstance().d(th);
                return null;
            }
        }
    }

    public static RequestBuilder requester(Context context) {
        return new RequestBuilder(context);
    }
}
