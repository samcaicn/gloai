package android.os;

import android.os.IBinder;
import android.util.Log;
import vendor.oplus.hardware.performance.IPerformance;
import vendor.oplus.hardware.performance.OsvelteVersionRet;
import vendor.oplus.hardware.performance.ProcMemStatRet;
import vendor.oplus.hardware.performance.ProcReqHal;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class PerformanceManager {
    public static final int PROC_MS_32BIT = 16;
    public static final int PROC_MS_ALL_MEMINFO = 141311;
    public static final int PROC_MS_ANON = 128;
    public static final int PROC_MS_ASHMEM = 4096;
    public static final int PROC_MS_COMM = 32;
    public static final int PROC_MS_COMMON = 2047;
    public static final int PROC_MS_DMABUF = 8192;
    public static final int PROC_MS_FILE = 256;
    public static final int PROC_MS_GPU = 131072;
    public static final int PROC_MS_INFO = 63;
    public static final int PROC_MS_JAVAHEAP = 65536;
    public static final int PROC_MS_MM = 1984;
    public static final int PROC_MS_NATIVEHEAP = 32768;
    public static final int PROC_MS_NR_FDS = 2048;
    public static final int PROC_MS_OOM_SCORE_ADJ = 8;
    public static final int PROC_MS_PID = 2;
    public static final int PROC_MS_PPID = 4;
    public static final int PROC_MS_PSS = 16384;
    public static final int PROC_MS_SHMEM = 512;
    public static final int PROC_MS_SWAP = 1024;
    public static final int PROC_MS_UID = 1;
    public static final int PROC_MS_VSS = 64;
    private static final String TAG = "PerformanceManager";
    private static IPerformance sPerformanceService = null;

    private static IPerformance getPerformanceService() {
        if (sPerformanceService == null) {
            try {
                sPerformanceService = IPerformance.Stub.asInterface(ServiceManager.getService("vendor.oplus.hardware.performance.IPerformance/default"));
                sPerformanceService.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: android.os.PerformanceManager$$ExternalSyntheticLambda0
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        PerformanceManager.lambda$getPerformanceService$0();
                    }
                }, 0);
            } catch (Exception e) {
                Log.e(TAG, "Failed to get performance hal service", e);
            }
        }
        return sPerformanceService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getPerformanceService$0() {
        Log.e(TAG, "Emmm, I died :(");
        sPerformanceService = null;
    }

    public static void disableMultiThreadOptimize() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.disableMultiThreadOptimize();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable multi thread optimization failed.", e);
        }
    }

    public static void enableMultiThreadOptimize() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.enableMultiThreadOptimize();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "enable multi thread optimization failed.", e);
        }
    }

    public static String getHICpuLoading() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHICpuLoading();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHICpuLoading failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIEmcdrvIowait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIEmcdrvIowait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHIEmcdrvIowait failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIIowaitHung() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIIowaitHung();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHIIowaitHung failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHISchedLatency() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHISchedLatency();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHISchedLatency failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIFsyncWait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIFsyncWait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get fync wait info failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIIowait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIIowait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get iowait info failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIUfsFeature() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIUfsFeature();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get ufs feature failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIIonWait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIIonWait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get ion wait info failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIAllocWait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIAllocWait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get alloc wait info failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIDState() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIDState();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get DState info failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIKswapdLoading() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIKswapdLoading();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get kswapd loading info failed.", e);
            return null;
        }
    }

    public static ProcReqHal getHIScmCall() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHIScmCall();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get scm_call info failed.", e);
            return null;
        }
    }

    public static String getHICpuInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getHICpuInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get scm_call info failed.", e);
            return null;
        }
    }

    public static void setSchedAssistScene(String sceneId) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setSchedAssistScene(sceneId);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "failed to set sched assist scene with scene_id=" + sceneId, e);
        }
    }

    public static void setSchedAssistImptTask(String imptInfo) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setSchedAssistImptTask(imptInfo);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "failed to set sched assist impt task with info: " + imptInfo, e);
        }
    }

    public static void setSlideboost(String boost) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setSlideboost(boost);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "failed to set slb with boost value=%d" + boost, e);
        }
    }

    public static void setFrameRate(String frameRate) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setFrameRate(frameRate);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "failed to set frame rate with rate=" + frameRate, e);
        }
    }

    public static void setFgUids(String fgUid) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setFgUids(fgUid);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "failed to set fg uid with uid=" + fgUid, e);
        }
    }

    public static int setProcessReclaim(String info) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.setProcessReclaim(info);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "failed to set process recalim with uid=" + info, e);
            return 0;
        }
    }

    public static int getKernelVersion() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getKernelVersion();
            }
            return -1;
        } catch (RemoteException e) {
            Log.e(TAG, "failed to get kernel version.", e);
            return -1;
        }
    }

    public static int existMemMonitor() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.existMemMonitor();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "memmonitor is not exist", e);
            return 0;
        }
    }

    public static int writeUxState(String uxState, String pid, String tid) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeUxState(uxState, pid, tid);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write ux state failed. pid is " + pid + " tid is " + tid + "ux is " + uxState, e);
            return 0;
        }
    }

    public static void enableTaskPlacementDecision() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.enableTaskPlacementDecision();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "enable TPD failed.", e);
        }
    }

    public static void disableTaskPlacementDecision() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.disableTaskPlacementDecision();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable TPD failed.", e);
        }
    }

    public static void setTpdSerialParams(String cmds) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setTpdSerialParams(cmds);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "set tpd_cmds failed.", e);
        }
    }

    public static void setTpdID(String param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setTpdID(param);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "set tpd_id failed.", e);
        }
    }

    public static void enableKmallocDebug() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.enableKmallocDebug();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "enable Kmalloc debug failed", e);
        }
    }

    public static void disableKmallocDebug() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.disableKmallocDebug();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable Kmalloc debug failed", e);
        }
    }

    public static void enableProcessReclaim() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.enableProcessReclaim();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "eable process reclaim failed", e);
        }
    }

    public static void disableProcessReclaim() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.disableProcessReclaim();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable process recalim failed", e);
        }
    }

    public static void enableVmallocDebug() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.enableVmallocDebug();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable vmalloc debug failed", e);
        }
    }

    public static void disableVmallocDebug() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.disableVmallocDebug();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable vmalloc debug failed", e);
        }
    }

    public static int writeKmallocDebugCreate(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeKmallocDebugCreate(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write Kmallocdebug info failed.", e);
            return 0;
        }
    }

    public static String readKmallocDebugCreate() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readKmallocDebugCreate();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read Kmallocdebug info failed.", e);
            return null;
        }
    }

    public static String getSchedlatency() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getschedlatency();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read schedlatency info failed.", e);
            return null;
        }
    }

    public static String getIowait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getiowait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read getiowait info failed.", e);
            return null;
        }
    }

    public static String getFsyncwait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getfsyncwait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read getfsyncwait info failed.", e);
            return null;
        }
    }

    public static String getIonwait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getionwait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read getionwait info failed.", e);
            return null;
        }
    }

    public static String getAllocwait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getallocwait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read getallocwait info failed.", e);
            return null;
        }
    }

    public static String getDstate() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getdstate();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read getdstate info failed.", e);
            return null;
        }
    }

    public static String getKmallocOrigin() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getKmallocOrigin();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get KmallocOrigin info failed.", e);
            return null;
        }
    }

    public static String getKmallocUsed() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getKmallocUsed();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get KmallocUsed info failed.", e);
            return null;
        }
    }

    public static int writeVaFeature(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeVaFeature(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write writeVaFeature info failed.", e);
            return 0;
        }
    }

    public static String readVaFeature() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readVaFeature();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "read readVaFeature info failed.", e);
            return null;
        }
    }

    public static String getVmallocDebug() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getVmallocDebug();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getVmallocDebug info failed.", e);
            return null;
        }
    }

    public static String getVmallocUsed() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getVmallocUsed();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getVmallocUsed info failed.", e);
            return null;
        }
    }

    public static int writeMemleakDetectThread(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeMemleakDetectThread(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write writeMemleakDetectThread info failed.", e);
            return 0;
        }
    }

    public static String readMemleakDetectThread() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readMemleakDetectThread();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "write readMemleakDetectThread info failed.", e);
            return null;
        }
    }

    public static String getVmallocHashCal() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getVmallocHashCal();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get VmallocHashCal info failed.", e);
            return null;
        }
    }

    public static String getMemMonitor() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getMemMonitor();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get mem monitor info failed.", e);
            return null;
        }
    }

    public static int writeMemMonitor(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeMemMonitor(buffer);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write mem monitor failed.", e);
            return 0;
        }
    }

    public static ProcMemStatRet readMemoryByPids(int[] pids, int flags) {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            ProcMemStatRet result = service.readMemoryByPids(pids, flags);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read memory by pids failed.", e);
            return null;
        }
    }

    public static OsvelteVersionRet readOsvelteVersion() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            OsvelteVersionRet result = service.readOsvelteVersion();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read osvelte version failed.", e);
            return null;
        }
    }

    public static String readJankCpuInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankCpuInfo();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read cpu_info failed.", e);
            return null;
        }
    }

    public static String readJankCpuInfoSig() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankCpuInfoSig();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read cpu_info_sig failed.", e);
            return null;
        }
    }

    public static String readJankCpuLoad() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankCpuLoad();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read cpu_load failed.", e);
            return null;
        }
    }

    public static String readJankCpuLoad32() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankCpuLoad32();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read cpu_load32 failed.", e);
            return null;
        }
    }

    public static String readJankCpuLoad32Scale() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankCpuLoad32Scale();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read cpu_load32_scale failed.", e);
            return null;
        }
    }

    public static String readJankCpuIndicator() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankCpuIndicator();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read load_indicator failed.", e);
            return null;
        }
    }

    public static String readJankTaskTrackByPid(int pid) {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankTaskTrackByPid(pid);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readJankTaskTrackByPid failed.", e);
            return null;
        }
    }

    public static String readJankTaskTrack() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankTaskTrack();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read task_track failed.", e);
            return null;
        }
    }

    public static void writeJankTaskTrackEnable(boolean enable) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeJankTaskTrackEnable(enable);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "write task_track_enable failed.", e);
        }
    }

    public static String readJankVersion() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readJankVersion();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read version failed.", e);
            return null;
        }
    }

    public static boolean isJankTaskTrackEnable() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return false;
            }
            boolean result = service.isJankTaskTrackEnable();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "isJankTaskTrackEnable failed.", e);
            return false;
        }
    }

    public static String readUxTaskTrack(int uPid, int rPid) {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readUxTaskTrack(uPid, rPid);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readUxTaskTrack failed.", e);
            return null;
        }
    }

    public static void addTaskTrackPid(int group, int pid, boolean clear) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.addTaskTrackPid(group, pid, clear);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "addTaskTrackPid failed.", e);
        }
    }

    public static void removeTaskTrackPid(int type, int pid) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.removeTaskTrackPid(type, pid);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "removeTaskTrackPid failed.", e);
        }
    }

    public static void clearTaskTrackGroup(int group) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.clearTaskTrackGroup(group);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "clearTaskTrackGroup failed.", e);
        }
    }

    public static String readClmEnable() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readClmEnable();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readClmEnable failed.", e);
            return null;
        }
    }

    public static void writeClmEnable(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeClmEnable(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeClmEnable failed.", e);
        }
    }

    public static String readFgFreqsThreshold() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readFgFreqsThreshold();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readFgFreqsThreshold failed.", e);
            return null;
        }
    }

    public static void writeFgFreqsThreshold(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeFgFreqsThreshold(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeFgFreqsThreshold failed.", e);
        }
    }

    public static String readClmHighLoadAll() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readClmHighLoadAll();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readClmHighLoadAll failed.", e);
            return null;
        }
    }

    public static void writeClmHighLoadAll(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeClmHighLoadAll(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeClmHighLoadAll failed.", e);
        }
    }

    public static String readClmHighLoadGrp() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readClmHighLoadGrp();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readClmHighLoadGrp failed.", e);
            return null;
        }
    }

    public static void writeClmHighLoadGrp(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeClmHighLoadGrp(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeClmHighLoadGrp failed.", e);
        }
    }

    public static void setClmThreshold(String buffer, int thresholdId) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setClmThreshold(buffer, thresholdId);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setClmThreshold failed.", e);
        }
    }

    public static String getClmThreshold(int thresholdId) {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.getClmThreshold(thresholdId);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getClmThreshold failed.", e);
            return null;
        }
    }

    public static String readClmLowLoadGrp() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readClmLowLoadGrp();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readClmLowLoadGrp failed.", e);
            return null;
        }
    }

    public static void writeClmLowLoadGrp(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeClmLowLoadGrp(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeClmLowLoadGrp failed.", e);
        }
    }

    public static String getClmMuxSwitch() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.getClmMuxSwitch();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "getClmMuxSwitch failed.", e);
            return null;
        }
    }

    public static void setClmMuxSwitch(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setClmMuxSwitch(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setClmMuxSwitch failed.", e);
        }
    }

    public static String readCallStack() {
        try {
            IPerformance service = getPerformanceService();
            if (service == null) {
                return null;
            }
            String result = service.readCallStack();
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "readCallStack failed.", e);
            return null;
        }
    }

    public static void enableDamonReclaim() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.enableDamonReclaim();
                Log.e(TAG, "enable damon reclaim succeed.");
            }
        } catch (RemoteException e) {
            Log.e(TAG, "enable damon reclaim failed.", e);
        }
    }

    public static void disableDamonReclaim() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.disableDamonReclaim();
                Log.e(TAG, "disable damon reclaim succeed.");
            }
        } catch (RemoteException e) {
            Log.e(TAG, "disable damon reclaim failed.", e);
        }
    }

    public static void setDamonReclaimWmarks(int metric, int high, int mid, int low) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setDamonReclaimWmarks(metric, high, mid, low);
                Log.e(TAG, "setDamonReclaimWmarks succeed.");
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setDamonReclaimWmarks failed.", e);
        }
    }

    public static void setDamonReclaimColdTime(int time) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setDamonReclaimColdTime(time);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setDamonReclaimColdTime failed.", e);
        }
    }

    public static void setDamonReclaimQuota(int ms, int sz, int reset) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setDamonReclaimQuota(ms, sz, reset);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setDamonReclaimQuota failed.", e);
        }
    }

    public static void setDamonReclaimMonitoring(int sample, int aggr) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setDamonReclaimMonitoring(sample, aggr);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "setDamonReclaimMonitoring failed.", e);
        }
    }

    public static int getUfsplusTwStatus() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getUfsplusTwStatus();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get Ufsplus Turbo write Status failed.", e);
            return 0;
        }
    }

    public static int getUfsplusHpbStatus() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getUfsplusHpbStatus();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get Ufsplus Hpb Status failed.", e);
            return 0;
        }
    }

    public static String getDevinfoUfsInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getDevinfoUfsInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get Devinfo Ufs Info failed.", e);
            return null;
        }
    }

    public static String getDevinfoDDRInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getDevinfoDDRInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get Devinfo DDR Info failed.", e);
            return null;
        }
    }

    public static String getDevinfoUfsVersionInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getDevinfoUfsVersionInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get Devinfo Ufs Version Info failed.", e);
            return null;
        }
    }

    public static String getDdrResidency() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getDdrResidency();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get Ddr Residency failed.", e);
            return null;
        }
    }

    public static String readOplusReserve3(int offset, int len) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readOplusReserve3(offset, len);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get Ddr Residency failed.", e);
            return null;
        }
    }

    public static int writeOplusReserve3(int offset, int len, String info) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeOplusReserve3(offset, len, info);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write Oplus Reserve3 failed.", e);
            return 0;
        }
    }

    public static String getUfsSignalRecordUpload() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getUfsSignalRecordUpload();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get Ufs Signal Record Upload failed.", e);
            return null;
        }
    }

    public static String readStorageFeature(String name, String addr, String isMulti) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readStorageFeature(name, addr, isMulti);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get fbarrier info from sysfs failed.", e);
            return null;
        }
    }

    public static int writeStorageFeature(String name, String addr, String isMulti, String cmd) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeStorageFeature(name, addr, isMulti, cmd);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write fbarrier enable failed.", e);
            return 0;
        }
    }

    public static String readIomonitorInfo(String procname) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readIomonitorInfo(procname);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "wreadIomonitorInfo failed.", e);
            return null;
        }
    }

    public static String readSgeInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readSgeInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readSgeInfo failed.", e);
            return null;
        }
    }

    public static String readSgeFreqInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readSgeFreqInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readSgeFreqInfo failed.", e);
            return null;
        }
    }

    public static int enableTaskCpustats() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.enableTaskCpustats();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "enableTaskCpustats failed.", e);
            return 0;
        }
    }

    public static int disableTaskCpustats() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.disableTaskCpustats();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "disableTaskCpustats failed.", e);
            return 0;
        }
    }

    public static String readCpuTaskstats() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readCpuTaskstats();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readCpuTaskstats failed.", e);
            return null;
        }
    }

    public static String getallocwait() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getallocwait();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getallocwait failed.", e);
            return null;
        }
    }

    public static String readTaskSchedInfo() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readTaskSchedInfo();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readTaskSchedInfo failed.", e);
            return null;
        }
    }

    public static void writeTaskSchedInfo(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeTaskSchedInfo(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeTaskSchedInfo failed.", e);
        }
    }

    public static void writePidsSet(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writePidsSet(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writePidsSet failed.", e);
        }
    }

    public static String readPidsSet() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readPidsSet();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readPidsSet failed.", e);
            return null;
        }
    }

    public static void writeSchedInfoThreshold(String buffer) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.writeSchedInfoThreshold(buffer);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "writeSchedInfoThreshold failed.", e);
        }
    }

    public static String readSchedInfoThreshold() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readSchedInfoThreshold();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readSchedInfoThreshold failed.", e);
            return null;
        }
    }

    public static String readDConvert() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readDConvert();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readDConvert failed.", e);
            return null;
        }
    }

    public static String readNandswapProc(String inProc) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readNandswapProc(inProc);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "readNandswapProc failed.", e);
            return null;
        }
    }

    public static int writeNandswapProc(String proc, String cmd) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeNandswapProc(proc, cmd);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "writeNandswapProc failed.", e);
            return 0;
        }
    }

    public static int getOswapVersion() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.getOswapVersion();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getOswapVersion failed.", e);
            return 0;
        }
    }

    public static int hybridswapZramParaWrite(int action, String str) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.hybridswap_zram_para_write(action, str);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "hybridswap_zram_para_write failed.", e);
            return 0;
        }
    }

    public static String hybridswapZramParaRead(int action) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.hybridswap_zram_para_read(action);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "hybridswap_zram_para_read failed.", e);
            return null;
        }
    }

    public static int hybridswapMemcgParaWrite(int action, String cgroup, String str) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.hybridswap_memcg_para_write(action, cgroup, str);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "hybridswap_memcg_para_write failed.", e);
            return 0;
        }
    }

    public static String hybridswapMemcgParaRead(int action, String cgroup) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.hybridswap_memcg_para_read(action, cgroup);
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "hybridswap_memcg_para_read failed.", e);
            return null;
        }
    }

    public static int setFreqGoverner(String value, int[] clusters) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.setFreqGoverner(value, clusters);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "setFreqGoverner failed. gov is " + value, e);
            return 0;
        }
    }

    public static int enableAudioPerf(String value) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.enableAudioPerf(value);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "enableAudioPerf failed.", e);
            return 0;
        }
    }

    public static int writeTmemoryMemory(String str) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeTmemoryMemory(str);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write tmemory memory failed.", e);
            return 0;
        }
    }

    public static int writeTmemorySwitch(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeTmemorySwitch(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write tmemory switch failed.", e);
            return 0;
        }
    }

    public static int writeTmemoryFlushBusy(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeTmemoryFlushBusy(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write tmemory flush busy failed.", e);
            return 0;
        }
    }

    public static int writeTmemoryFlushIdle(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeTmemoryFlushIdle(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write tmemory flush idle failed.", e);
            return 0;
        }
    }

    public static int writeTmemoryCapacity(int param) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.writeTmemoryCapacity(param);
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "write tmemory capacity failed.", e);
            return 0;
        }
    }

    public static String readTmemorySysdirtypages() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readTmemorySysdirtypages();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "write readTmemorySysdirtypages info failed.", e);
            return null;
        }
    }

    public static String readTmemoryDirtypages() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readTmemoryDirtypages();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "write readTmemoryDirtypages info failed.", e);
            return null;
        }
    }

    public static String readTmemoryErrorStat() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readTmemoryErrorStat();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "write readTmemoryErrorStat info failed.", e);
            return null;
        }
    }

    public static String readTmemoryIoLatency() {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                return service.readTmemoryIoLatency();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "write readTmemoryIoLatency info failed.", e);
            return null;
        }
    }

    public static void setImFlag(int pid, int im) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setImFlag(String.valueOf(pid), String.valueOf(im));
            }
        } catch (RemoteException e) {
            Log.e(TAG, "set systemServer pid failed", e);
        }
    }

    public static void setExtSchedProp(int pid, long sp) {
        try {
            IPerformance service = getPerformanceService();
            if (service != null) {
                service.setExtSchedProp(String.valueOf(pid), String.valueOf(sp));
            }
        } catch (RemoteException e) {
            Log.e(TAG, "set sched_prop failed", e);
        }
    }
}
