package vendor.oplus.hardware.performance;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPerformance extends IInterface {
    public static final String DESCRIPTOR = "vendor$oplus$hardware$performance$IPerformance".replace('$', '.');
    public static final String HASH = "1793a46921374981ed904d7581de10c119cca919";
    public static final int VERSION = 3;

    int addAcmDirName(String str, long j) throws RemoteException;

    int addAcmNomediaDirName(String str) throws RemoteException;

    int addAcmPkgName(String str, long j) throws RemoteException;

    int addTaskTrackPid(int i, int i2, boolean z) throws RemoteException;

    void clearTaskTrackGroup(int i) throws RemoteException;

    int delAcmDirName(String str) throws RemoteException;

    int delAcmNomediaDirName(String str) throws RemoteException;

    int delAcmPkgName(String str) throws RemoteException;

    int disableDamonReclaim() throws RemoteException;

    int disableKmallocDebug() throws RemoteException;

    int disableMultiThreadOptimize() throws RemoteException;

    int disableProcessReclaim() throws RemoteException;

    int disableTaskCpustats() throws RemoteException;

    int disableTaskPlacementDecision() throws RemoteException;

    int disableVmallocDebug() throws RemoteException;

    int enableAudioPerf(String str) throws RemoteException;

    int enableDamonReclaim() throws RemoteException;

    int enableKmallocDebug() throws RemoteException;

    int enableMultiThreadOptimize() throws RemoteException;

    int enableProcessReclaim() throws RemoteException;

    int enableTaskCpustats() throws RemoteException;

    int enableTaskPlacementDecision() throws RemoteException;

    int enableVmallocDebug() throws RemoteException;

    int existMemMonitor() throws RemoteException;

    long getAcmDirFlag(String str) throws RemoteException;

    int getAcmOpstat() throws RemoteException;

    long getAcmPkgFlag(String str) throws RemoteException;

    String getClmMuxSwitch() throws RemoteException;

    String getClmThreshold(int i) throws RemoteException;

    String getDdrResidency() throws RemoteException;

    String getDevinfoDDRInfo() throws RemoteException;

    String getDevinfoUfsInfo() throws RemoteException;

    String getDevinfoUfsVersionInfo() throws RemoteException;

    String getExt4FragScore(String str) throws RemoteException;

    String getExt4FreefragInfo(String str) throws RemoteException;

    String getF2fsMovedBlks() throws RemoteException;

    ProcReqHal getHIAllocWait() throws RemoteException;

    String getHICpuInfo() throws RemoteException;

    String getHICpuLoading() throws RemoteException;

    ProcReqHal getHIDState() throws RemoteException;

    ProcReqHal getHIEmcdrvIowait() throws RemoteException;

    ProcReqHal getHIFsyncWait() throws RemoteException;

    ProcReqHal getHIIonWait() throws RemoteException;

    ProcReqHal getHIIowait() throws RemoteException;

    ProcReqHal getHIIowaitHung() throws RemoteException;

    ProcReqHal getHIKswapdLoading() throws RemoteException;

    ProcReqHal getHISchedLatency() throws RemoteException;

    ProcReqHal getHIScmCall() throws RemoteException;

    ProcReqHal getHIUfsFeature() throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    int getKernelVersion() throws RemoteException;

    String getKmallocDebug() throws RemoteException;

    String getKmallocOrigin() throws RemoteException;

    String getKmallocUsed() throws RemoteException;

    String getMemMonitor() throws RemoteException;

    int getOswapVersion() throws RemoteException;

    String getUfsSignalRecordUpload() throws RemoteException;

    int getUfsplusHpbStatus() throws RemoteException;

    int getUfsplusTwStatus() throws RemoteException;

    String getVmallocDebug() throws RemoteException;

    String getVmallocHashCal() throws RemoteException;

    String getVmallocUsed() throws RemoteException;

    TaskWakeInfo getWakeThreadsAffinityOrdered(String str, int i) throws RemoteException;

    String getallocwait() throws RemoteException;

    String getdstate() throws RemoteException;

    String getfsyncwait() throws RemoteException;

    String getionwait() throws RemoteException;

    String getiowait() throws RemoteException;

    String getschedlatency() throws RemoteException;

    String hybridswap_memcg_para_read(int i, String str) throws RemoteException;

    int hybridswap_memcg_para_write(int i, String str, String str2) throws RemoteException;

    String hybridswap_zram_para_read(int i) throws RemoteException;

    int hybridswap_zram_para_write(int i, String str) throws RemoteException;

    boolean isJankTaskTrackEnable() throws RemoteException;

    int perProcessMemReadahead(int i, int i2, int i3) throws RemoteException;

    int perProcessMemReclaim(int i, int i2, int i3) throws RemoteException;

    String readCallStack() throws RemoteException;

    String readClmEnable() throws RemoteException;

    String readClmHighLoadAll() throws RemoteException;

    String readClmHighLoadGrp() throws RemoteException;

    String readClmLowLoadGrp() throws RemoteException;

    String readCpuTaskstats() throws RemoteException;

    String readDBacktrace() throws RemoteException;

    String readDConvert() throws RemoteException;

    String readFgFreqsThreshold() throws RemoteException;

    String readIOBacktrace() throws RemoteException;

    String readIomonitorInfo(String str) throws RemoteException;

    String readJankCpuIndicator() throws RemoteException;

    String readJankCpuInfo() throws RemoteException;

    String readJankCpuInfoSig() throws RemoteException;

    String readJankCpuLoad() throws RemoteException;

    String readJankCpuLoad32() throws RemoteException;

    String readJankCpuLoad32Scale() throws RemoteException;

    String readJankTaskTrack() throws RemoteException;

    String readJankTaskTrackByPid(int i) throws RemoteException;

    String readJankVersion() throws RemoteException;

    String readKmallocDebugCreate() throws RemoteException;

    String readLimitTable() throws RemoteException;

    String readMemleakDetectThread() throws RemoteException;

    ProcMemStatRet readMemoryByPids(int[] iArr, int i) throws RemoteException;

    ProcMemStatRet readMemoryByUids(int[] iArr, int i) throws RemoteException;

    String readNandswapProc(String str) throws RemoteException;

    String readNormalizeRealTime() throws RemoteException;

    String readNormalizeRunningTime() throws RemoteException;

    String readOplusReserve3(int i, int i2) throws RemoteException;

    OsvelteVersionRet readOsvelteVersion() throws RemoteException;

    String readPidsSet() throws RemoteException;

    String readRealTime() throws RemoteException;

    String readRunningTime() throws RemoteException;

    String readSchedInfoThreshold() throws RemoteException;

    String readSgeFreqInfo() throws RemoteException;

    String readSgeInfo() throws RemoteException;

    String readStorageFeature(String str, String str2, String str3) throws RemoteException;

    String readTargetProcess(String str) throws RemoteException;

    String readTaskCpustatsEnable() throws RemoteException;

    String readTaskSchedInfo() throws RemoteException;

    String readTidsSet() throws RemoteException;

    String readTmemoryDirtypages() throws RemoteException;

    String readTmemoryErrorStat() throws RemoteException;

    String readTmemoryIoLatency() throws RemoteException;

    String readTmemorySysdirtypages() throws RemoteException;

    String readUxTaskTrack(int i, int i2) throws RemoteException;

    String readVaFeature() throws RemoteException;

    String readVersion() throws RemoteException;

    void removeTaskTrackPid(int i, int i2) throws RemoteException;

    int searchAcmNomediaDirName(String str) throws RemoteException;

    int setAcmOpstat(int i) throws RemoteException;

    void setClmMuxSwitch(String str) throws RemoteException;

    void setClmThreshold(String str, int i) throws RemoteException;

    int setDamonReclaimColdTime(int i) throws RemoteException;

    int setDamonReclaimMonitoring(int i, int i2) throws RemoteException;

    int setDamonReclaimQuota(int i, int i2, int i3) throws RemoteException;

    int setDamonReclaimWmarks(int i, int i2, int i3, int i4) throws RemoteException;

    void setExtSchedProp(String str, String str2) throws RemoteException;

    void setFgUids(String str) throws RemoteException;

    void setFrameRate(String str) throws RemoteException;

    int setFreqGoverner(String str, int[] iArr) throws RemoteException;

    void setImFlag(String str, String str2) throws RemoteException;

    int setProcessReclaim(String str) throws RemoteException;

    void setSchedAssistImptTask(String str) throws RemoteException;

    void setSchedAssistScene(String str) throws RemoteException;

    void setSlideboost(String str) throws RemoteException;

    int setTpdID(String str) throws RemoteException;

    int setTpdSerialParams(String str) throws RemoteException;

    int setWakeSeedThread(String str, boolean z, boolean z2) throws RemoteException;

    void writeClmEnable(String str) throws RemoteException;

    void writeClmHighLoadAll(String str) throws RemoteException;

    void writeClmHighLoadGrp(String str) throws RemoteException;

    void writeClmLowLoadGrp(String str) throws RemoteException;

    void writeDBacktrace(String str) throws RemoteException;

    void writeFgFreqsThreshold(String str) throws RemoteException;

    void writeIOBacktrace(String str) throws RemoteException;

    void writeJankTaskTrackEnable(boolean z) throws RemoteException;

    int writeKmallocDebugCreate(int i) throws RemoteException;

    int writeKmallocDebugCreateWithType(String str) throws RemoteException;

    int writeMemMonitor(String str) throws RemoteException;

    int writeMemleakDetectThread(int i) throws RemoteException;

    int writeMonitorStatus(String str) throws RemoteException;

    int writeNandswapProc(String str, String str2) throws RemoteException;

    int writeOplusReserve3(int i, int i2, String str) throws RemoteException;

    void writePidsSet(String str) throws RemoteException;

    void writeSchedInfoThreshold(String str) throws RemoteException;

    int writeStorageFeature(String str, String str2, String str3, String str4) throws RemoteException;

    void writeTaskSchedInfo(String str) throws RemoteException;

    void writeTidsSet(String str) throws RemoteException;

    int writeTmemoryCapacity(int i) throws RemoteException;

    int writeTmemoryFlushBusy(int i) throws RemoteException;

    int writeTmemoryFlushIdle(int i) throws RemoteException;

    int writeTmemoryHighWaterRatio(int i) throws RemoteException;

    int writeTmemoryMemory(String str) throws RemoteException;

    int writeTmemorySwitch(int i) throws RemoteException;

    int writeUxState(String str, String str2, String str3) throws RemoteException;

    int writeVaFeature(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IPerformance {
        @Override // vendor.oplus.hardware.performance.IPerformance
        public int addAcmDirName(String dirname, long flag) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int addAcmNomediaDirName(String dirname) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int addAcmPkgName(String pkgname, long flag) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int addTaskTrackPid(int group, int pid, boolean clear) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void clearTaskTrackGroup(int group) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int delAcmDirName(String dirname) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int delAcmNomediaDirName(String dirname) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int delAcmPkgName(String pkgname) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableDamonReclaim() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableKmallocDebug() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableMultiThreadOptimize() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableProcessReclaim() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableTaskCpustats() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableTaskPlacementDecision() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int disableVmallocDebug() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableDamonReclaim() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableKmallocDebug() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableMultiThreadOptimize() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableProcessReclaim() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableTaskCpustats() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableTaskPlacementDecision() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableVmallocDebug() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int existMemMonitor() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public long getAcmDirFlag(String dirname) throws RemoteException {
            return 0L;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int getAcmOpstat() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public long getAcmPkgFlag(String pkgname) throws RemoteException {
            return 0L;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getDdrResidency() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getDevinfoUfsInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getDevinfoDDRInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getDevinfoUfsVersionInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getExt4FragScore(String devpath) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getExt4FreefragInfo(String devpath) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getF2fsMovedBlks() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIAllocWait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getHICpuInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getHICpuLoading() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIDState() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIEmcdrvIowait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIFsyncWait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIIonWait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIIowait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIIowaitHung() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIKswapdLoading() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHISchedLatency() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIScmCall() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcReqHal getHIUfsFeature() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int getKernelVersion() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getKmallocDebug() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getKmallocOrigin() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getKmallocUsed() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getMemMonitor() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int getOswapVersion() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getUfsSignalRecordUpload() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int getUfsplusHpbStatus() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int getUfsplusTwStatus() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getVmallocDebug() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getVmallocHashCal() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getVmallocUsed() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getallocwait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getdstate() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getfsyncwait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getionwait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getiowait() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getschedlatency() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String hybridswap_memcg_para_read(int action, String cgroup) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int hybridswap_memcg_para_write(int action, String cgroup, String str) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String hybridswap_zram_para_read(int action) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int hybridswap_zram_para_write(int action, String str) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public boolean isJankTaskTrackEnable() throws RemoteException {
            return false;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int perProcessMemReadahead(int uid, int pid, int type) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int perProcessMemReclaim(int uid, int pid, int type) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readCallStack() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readClmEnable() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readClmHighLoadAll() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readClmHighLoadGrp() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readClmLowLoadGrp() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readCpuTaskstats() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readDBacktrace() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readDConvert() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readFgFreqsThreshold() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readIOBacktrace() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readIomonitorInfo(String procname) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankCpuIndicator() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankCpuInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankCpuInfoSig() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankCpuLoad() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankCpuLoad32() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankCpuLoad32Scale() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankTaskTrack() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankTaskTrackByPid(int pid) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readJankVersion() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readKmallocDebugCreate() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readLimitTable() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readMemleakDetectThread() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcMemStatRet readMemoryByPids(int[] pids, int flags) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public ProcMemStatRet readMemoryByUids(int[] uids, int flags) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readNandswapProc(String inProc) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readNormalizeRealTime() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readNormalizeRunningTime() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readOplusReserve3(int offset, int len) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public OsvelteVersionRet readOsvelteVersion() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readPidsSet() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readRealTime() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readRunningTime() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readSchedInfoThreshold() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readSgeFreqInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readSgeInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readStorageFeature(String name, String addr, String isMulti) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTargetProcess(String buffer) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTaskCpustatsEnable() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTaskSchedInfo() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTidsSet() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readUxTaskTrack(int uPid, int rPid) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readVaFeature() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readVersion() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void removeTaskTrackPid(int group, int pid) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int searchAcmNomediaDirName(String dirname) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setAcmOpstat(int flag) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setDamonReclaimColdTime(int cold_time) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setDamonReclaimMonitoring(int sample, int aggr) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setDamonReclaimQuota(int quota_ms, int quota_sz, int reset_interval) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setDamonReclaimWmarks(int metric, int high, int mid, int low) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setFgUids(String fg_uid) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setFrameRate(String frame_rate) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setImFlag(String pid, String im_flag) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setProcessReclaim(String info) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setSchedAssistImptTask(String impt_info) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setSchedAssistScene(String scene_id) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setSlideboost(String boost) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setTpdID(String param) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setTpdSerialParams(String params) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeClmEnable(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeClmHighLoadAll(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeClmHighLoadGrp(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeClmLowLoadGrp(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeDBacktrace(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeFgFreqsThreshold(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeIOBacktrace(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeJankTaskTrackEnable(boolean enable) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeKmallocDebugCreate(int kcreate) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeKmallocDebugCreateWithType(String type) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeMemMonitor(String buffer) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeMemleakDetectThread(int memdect) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeMonitorStatus(String buffer) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeNandswapProc(String inProc, String cmd) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeOplusReserve3(int offset, int len, String info) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writePidsSet(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeSchedInfoThreshold(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeStorageFeature(String name, String addr, String isMulti, String cmd) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeTaskSchedInfo(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void writeTidsSet(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeUxState(String ux_state, String pid, String tid) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeVaFeature(int vafeature) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setFreqGoverner(String gov_name, int[] clusters) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int enableAudioPerf(String value) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeTmemoryMemory(String str) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeTmemorySwitch(int param) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeTmemoryFlushBusy(int param) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeTmemoryFlushIdle(int param) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeTmemoryCapacity(int param) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int writeTmemoryHighWaterRatio(int param) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTmemorySysdirtypages() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTmemoryDirtypages() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTmemoryErrorStat() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String readTmemoryIoLatency() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getClmThreshold(int threshold_id) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getClmMuxSwitch() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setClmThreshold(String buffer, int threshold_id) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setClmMuxSwitch(String buffer) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int setWakeSeedThread(String tid, boolean identify_type, boolean inUid) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public TaskWakeInfo getWakeThreadsAffinityOrdered(String handle, int size) throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public void setExtSchedProp(String pid, String prop) throws RemoteException {
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.oplus.hardware.performance.IPerformance
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IPerformance {
        static final int TRANSACTION_addAcmDirName = 1;
        static final int TRANSACTION_addAcmNomediaDirName = 2;
        static final int TRANSACTION_addAcmPkgName = 3;
        static final int TRANSACTION_addTaskTrackPid = 4;
        static final int TRANSACTION_clearTaskTrackGroup = 5;
        static final int TRANSACTION_delAcmDirName = 6;
        static final int TRANSACTION_delAcmNomediaDirName = 7;
        static final int TRANSACTION_delAcmPkgName = 8;
        static final int TRANSACTION_disableDamonReclaim = 9;
        static final int TRANSACTION_disableKmallocDebug = 10;
        static final int TRANSACTION_disableMultiThreadOptimize = 11;
        static final int TRANSACTION_disableProcessReclaim = 12;
        static final int TRANSACTION_disableTaskCpustats = 13;
        static final int TRANSACTION_disableTaskPlacementDecision = 14;
        static final int TRANSACTION_disableVmallocDebug = 15;
        static final int TRANSACTION_enableAudioPerf = 155;
        static final int TRANSACTION_enableDamonReclaim = 16;
        static final int TRANSACTION_enableKmallocDebug = 17;
        static final int TRANSACTION_enableMultiThreadOptimize = 18;
        static final int TRANSACTION_enableProcessReclaim = 19;
        static final int TRANSACTION_enableTaskCpustats = 20;
        static final int TRANSACTION_enableTaskPlacementDecision = 21;
        static final int TRANSACTION_enableVmallocDebug = 22;
        static final int TRANSACTION_existMemMonitor = 23;
        static final int TRANSACTION_getAcmDirFlag = 24;
        static final int TRANSACTION_getAcmOpstat = 25;
        static final int TRANSACTION_getAcmPkgFlag = 26;
        static final int TRANSACTION_getClmMuxSwitch = 167;
        static final int TRANSACTION_getClmThreshold = 166;
        static final int TRANSACTION_getDdrResidency = 27;
        static final int TRANSACTION_getDevinfoDDRInfo = 29;
        static final int TRANSACTION_getDevinfoUfsInfo = 28;
        static final int TRANSACTION_getDevinfoUfsVersionInfo = 30;
        static final int TRANSACTION_getExt4FragScore = 31;
        static final int TRANSACTION_getExt4FreefragInfo = 32;
        static final int TRANSACTION_getF2fsMovedBlks = 33;
        static final int TRANSACTION_getHIAllocWait = 34;
        static final int TRANSACTION_getHICpuInfo = 35;
        static final int TRANSACTION_getHICpuLoading = 36;
        static final int TRANSACTION_getHIDState = 37;
        static final int TRANSACTION_getHIEmcdrvIowait = 38;
        static final int TRANSACTION_getHIFsyncWait = 39;
        static final int TRANSACTION_getHIIonWait = 40;
        static final int TRANSACTION_getHIIowait = 41;
        static final int TRANSACTION_getHIIowaitHung = 42;
        static final int TRANSACTION_getHIKswapdLoading = 43;
        static final int TRANSACTION_getHISchedLatency = 44;
        static final int TRANSACTION_getHIScmCall = 45;
        static final int TRANSACTION_getHIUfsFeature = 46;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_getKernelVersion = 47;
        static final int TRANSACTION_getKmallocDebug = 48;
        static final int TRANSACTION_getKmallocOrigin = 49;
        static final int TRANSACTION_getKmallocUsed = 50;
        static final int TRANSACTION_getMemMonitor = 51;
        static final int TRANSACTION_getOswapVersion = 52;
        static final int TRANSACTION_getUfsSignalRecordUpload = 53;
        static final int TRANSACTION_getUfsplusHpbStatus = 54;
        static final int TRANSACTION_getUfsplusTwStatus = 55;
        static final int TRANSACTION_getVmallocDebug = 56;
        static final int TRANSACTION_getVmallocHashCal = 57;
        static final int TRANSACTION_getVmallocUsed = 58;
        static final int TRANSACTION_getWakeThreadsAffinityOrdered = 171;
        static final int TRANSACTION_getallocwait = 59;
        static final int TRANSACTION_getdstate = 60;
        static final int TRANSACTION_getfsyncwait = 61;
        static final int TRANSACTION_getionwait = 62;
        static final int TRANSACTION_getiowait = 63;
        static final int TRANSACTION_getschedlatency = 64;
        static final int TRANSACTION_hybridswap_memcg_para_read = 65;
        static final int TRANSACTION_hybridswap_memcg_para_write = 66;
        static final int TRANSACTION_hybridswap_zram_para_read = 67;
        static final int TRANSACTION_hybridswap_zram_para_write = 68;
        static final int TRANSACTION_isJankTaskTrackEnable = 69;
        static final int TRANSACTION_perProcessMemReadahead = 70;
        static final int TRANSACTION_perProcessMemReclaim = 71;
        static final int TRANSACTION_readCallStack = 72;
        static final int TRANSACTION_readClmEnable = 73;
        static final int TRANSACTION_readClmHighLoadAll = 74;
        static final int TRANSACTION_readClmHighLoadGrp = 75;
        static final int TRANSACTION_readClmLowLoadGrp = 76;
        static final int TRANSACTION_readCpuTaskstats = 77;
        static final int TRANSACTION_readDBacktrace = 78;
        static final int TRANSACTION_readDConvert = 79;
        static final int TRANSACTION_readFgFreqsThreshold = 80;
        static final int TRANSACTION_readIOBacktrace = 81;
        static final int TRANSACTION_readIomonitorInfo = 82;
        static final int TRANSACTION_readJankCpuIndicator = 83;
        static final int TRANSACTION_readJankCpuInfo = 84;
        static final int TRANSACTION_readJankCpuInfoSig = 85;
        static final int TRANSACTION_readJankCpuLoad = 86;
        static final int TRANSACTION_readJankCpuLoad32 = 87;
        static final int TRANSACTION_readJankCpuLoad32Scale = 88;
        static final int TRANSACTION_readJankTaskTrack = 89;
        static final int TRANSACTION_readJankTaskTrackByPid = 90;
        static final int TRANSACTION_readJankVersion = 91;
        static final int TRANSACTION_readKmallocDebugCreate = 92;
        static final int TRANSACTION_readLimitTable = 93;
        static final int TRANSACTION_readMemleakDetectThread = 94;
        static final int TRANSACTION_readMemoryByPids = 95;
        static final int TRANSACTION_readMemoryByUids = 96;
        static final int TRANSACTION_readNandswapProc = 97;
        static final int TRANSACTION_readNormalizeRealTime = 98;
        static final int TRANSACTION_readNormalizeRunningTime = 99;
        static final int TRANSACTION_readOplusReserve3 = 100;
        static final int TRANSACTION_readOsvelteVersion = 101;
        static final int TRANSACTION_readPidsSet = 102;
        static final int TRANSACTION_readRealTime = 103;
        static final int TRANSACTION_readRunningTime = 104;
        static final int TRANSACTION_readSchedInfoThreshold = 105;
        static final int TRANSACTION_readSgeFreqInfo = 106;
        static final int TRANSACTION_readSgeInfo = 107;
        static final int TRANSACTION_readStorageFeature = 108;
        static final int TRANSACTION_readTargetProcess = 109;
        static final int TRANSACTION_readTaskCpustatsEnable = 110;
        static final int TRANSACTION_readTaskSchedInfo = 111;
        static final int TRANSACTION_readTidsSet = 112;
        static final int TRANSACTION_readTmemoryDirtypages = 163;
        static final int TRANSACTION_readTmemoryErrorStat = 164;
        static final int TRANSACTION_readTmemoryIoLatency = 165;
        static final int TRANSACTION_readTmemorySysdirtypages = 162;
        static final int TRANSACTION_readUxTaskTrack = 113;
        static final int TRANSACTION_readVaFeature = 114;
        static final int TRANSACTION_readVersion = 115;
        static final int TRANSACTION_removeTaskTrackPid = 116;
        static final int TRANSACTION_searchAcmNomediaDirName = 117;
        static final int TRANSACTION_setAcmOpstat = 118;
        static final int TRANSACTION_setClmMuxSwitch = 169;
        static final int TRANSACTION_setClmThreshold = 168;
        static final int TRANSACTION_setDamonReclaimColdTime = 119;
        static final int TRANSACTION_setDamonReclaimMonitoring = 120;
        static final int TRANSACTION_setDamonReclaimQuota = 121;
        static final int TRANSACTION_setDamonReclaimWmarks = 122;
        static final int TRANSACTION_setExtSchedProp = 172;
        static final int TRANSACTION_setFgUids = 123;
        static final int TRANSACTION_setFrameRate = 124;
        static final int TRANSACTION_setFreqGoverner = 154;
        static final int TRANSACTION_setImFlag = 125;
        static final int TRANSACTION_setProcessReclaim = 126;
        static final int TRANSACTION_setSchedAssistImptTask = 127;
        static final int TRANSACTION_setSchedAssistScene = 128;
        static final int TRANSACTION_setSlideboost = 129;
        static final int TRANSACTION_setTpdID = 130;
        static final int TRANSACTION_setTpdSerialParams = 131;
        static final int TRANSACTION_setWakeSeedThread = 170;
        static final int TRANSACTION_writeClmEnable = 132;
        static final int TRANSACTION_writeClmHighLoadAll = 133;
        static final int TRANSACTION_writeClmHighLoadGrp = 134;
        static final int TRANSACTION_writeClmLowLoadGrp = 135;
        static final int TRANSACTION_writeDBacktrace = 136;
        static final int TRANSACTION_writeFgFreqsThreshold = 137;
        static final int TRANSACTION_writeIOBacktrace = 138;
        static final int TRANSACTION_writeJankTaskTrackEnable = 139;
        static final int TRANSACTION_writeKmallocDebugCreate = 140;
        static final int TRANSACTION_writeKmallocDebugCreateWithType = 141;
        static final int TRANSACTION_writeMemMonitor = 142;
        static final int TRANSACTION_writeMemleakDetectThread = 143;
        static final int TRANSACTION_writeMonitorStatus = 144;
        static final int TRANSACTION_writeNandswapProc = 145;
        static final int TRANSACTION_writeOplusReserve3 = 146;
        static final int TRANSACTION_writePidsSet = 147;
        static final int TRANSACTION_writeSchedInfoThreshold = 148;
        static final int TRANSACTION_writeStorageFeature = 149;
        static final int TRANSACTION_writeTaskSchedInfo = 150;
        static final int TRANSACTION_writeTidsSet = 151;
        static final int TRANSACTION_writeTmemoryCapacity = 160;
        static final int TRANSACTION_writeTmemoryFlushBusy = 158;
        static final int TRANSACTION_writeTmemoryFlushIdle = 159;
        static final int TRANSACTION_writeTmemoryHighWaterRatio = 161;
        static final int TRANSACTION_writeTmemoryMemory = 156;
        static final int TRANSACTION_writeTmemorySwitch = 157;
        static final int TRANSACTION_writeUxState = 152;
        static final int TRANSACTION_writeVaFeature = 153;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static IPerformance asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IPerformance)) {
                return (IPerformance) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String descriptor = DESCRIPTOR;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(descriptor);
            }
            if (code == 1598968902) {
                reply.writeString(descriptor);
                return true;
            }
            if (code == 16777215) {
                reply.writeNoException();
                reply.writeInt(getInterfaceVersion());
                return true;
            }
            if (code == TRANSACTION_getInterfaceHash) {
                reply.writeNoException();
                reply.writeString(getInterfaceHash());
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    long _arg1 = data.readLong();
                    data.enforceNoDataAvail();
                    int _result = addAcmDirName(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    int _result2 = addAcmNomediaDirName(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    long _arg12 = data.readLong();
                    data.enforceNoDataAvail();
                    int _result3 = addAcmPkgName(_arg03, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg13 = data.readInt();
                    boolean _arg2 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result4 = addTaskTrackPid(_arg04, _arg13, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    clearTaskTrackGroup(_arg05);
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    int _result5 = delAcmDirName(_arg06);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    int _result6 = delAcmNomediaDirName(_arg07);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 8:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    int _result7 = delAcmPkgName(_arg08);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 9:
                    int _result8 = disableDamonReclaim();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 10:
                    int _result9 = disableKmallocDebug();
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 11:
                    int _result10 = disableMultiThreadOptimize();
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 12:
                    int _result11 = disableProcessReclaim();
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 13:
                    int _result12 = disableTaskCpustats();
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 14:
                    int _result13 = disableTaskPlacementDecision();
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 15:
                    int _result14 = disableVmallocDebug();
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 16:
                    int _result15 = enableDamonReclaim();
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 17:
                    int _result16 = enableKmallocDebug();
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 18:
                    int _result17 = enableMultiThreadOptimize();
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 19:
                    int _result18 = enableProcessReclaim();
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 20:
                    int _result19 = enableTaskCpustats();
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 21:
                    int _result20 = enableTaskPlacementDecision();
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 22:
                    int _result21 = enableVmallocDebug();
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 23:
                    int _result22 = existMemMonitor();
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 24:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    long _result23 = getAcmDirFlag(_arg09);
                    reply.writeNoException();
                    reply.writeLong(_result23);
                    return true;
                case 25:
                    int _result24 = getAcmOpstat();
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 26:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    long _result25 = getAcmPkgFlag(_arg010);
                    reply.writeNoException();
                    reply.writeLong(_result25);
                    return true;
                case 27:
                    String _result26 = getDdrResidency();
                    reply.writeNoException();
                    reply.writeString(_result26);
                    return true;
                case 28:
                    String _result27 = getDevinfoUfsInfo();
                    reply.writeNoException();
                    reply.writeString(_result27);
                    return true;
                case 29:
                    String _result28 = getDevinfoDDRInfo();
                    reply.writeNoException();
                    reply.writeString(_result28);
                    return true;
                case 30:
                    String _result29 = getDevinfoUfsVersionInfo();
                    reply.writeNoException();
                    reply.writeString(_result29);
                    return true;
                case 31:
                    String _arg011 = data.readString();
                    data.enforceNoDataAvail();
                    String _result30 = getExt4FragScore(_arg011);
                    reply.writeNoException();
                    reply.writeString(_result30);
                    return true;
                case 32:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    String _result31 = getExt4FreefragInfo(_arg012);
                    reply.writeNoException();
                    reply.writeString(_result31);
                    return true;
                case 33:
                    String _result32 = getF2fsMovedBlks();
                    reply.writeNoException();
                    reply.writeString(_result32);
                    return true;
                case 34:
                    ProcReqHal _result33 = getHIAllocWait();
                    reply.writeNoException();
                    reply.writeTypedObject(_result33, 1);
                    return true;
                case 35:
                    String _result34 = getHICpuInfo();
                    reply.writeNoException();
                    reply.writeString(_result34);
                    return true;
                case 36:
                    String _result35 = getHICpuLoading();
                    reply.writeNoException();
                    reply.writeString(_result35);
                    return true;
                case 37:
                    ProcReqHal _result36 = getHIDState();
                    reply.writeNoException();
                    reply.writeTypedObject(_result36, 1);
                    return true;
                case 38:
                    ProcReqHal _result37 = getHIEmcdrvIowait();
                    reply.writeNoException();
                    reply.writeTypedObject(_result37, 1);
                    return true;
                case 39:
                    ProcReqHal _result38 = getHIFsyncWait();
                    reply.writeNoException();
                    reply.writeTypedObject(_result38, 1);
                    return true;
                case 40:
                    ProcReqHal _result39 = getHIIonWait();
                    reply.writeNoException();
                    reply.writeTypedObject(_result39, 1);
                    return true;
                case 41:
                    ProcReqHal _result40 = getHIIowait();
                    reply.writeNoException();
                    reply.writeTypedObject(_result40, 1);
                    return true;
                case 42:
                    ProcReqHal _result41 = getHIIowaitHung();
                    reply.writeNoException();
                    reply.writeTypedObject(_result41, 1);
                    return true;
                case 43:
                    ProcReqHal _result42 = getHIKswapdLoading();
                    reply.writeNoException();
                    reply.writeTypedObject(_result42, 1);
                    return true;
                case 44:
                    ProcReqHal _result43 = getHISchedLatency();
                    reply.writeNoException();
                    reply.writeTypedObject(_result43, 1);
                    return true;
                case 45:
                    ProcReqHal _result44 = getHIScmCall();
                    reply.writeNoException();
                    reply.writeTypedObject(_result44, 1);
                    return true;
                case 46:
                    ProcReqHal _result45 = getHIUfsFeature();
                    reply.writeNoException();
                    reply.writeTypedObject(_result45, 1);
                    return true;
                case 47:
                    int _result46 = getKernelVersion();
                    reply.writeNoException();
                    reply.writeInt(_result46);
                    return true;
                case 48:
                    String _result47 = getKmallocDebug();
                    reply.writeNoException();
                    reply.writeString(_result47);
                    return true;
                case 49:
                    String _result48 = getKmallocOrigin();
                    reply.writeNoException();
                    reply.writeString(_result48);
                    return true;
                case 50:
                    String _result49 = getKmallocUsed();
                    reply.writeNoException();
                    reply.writeString(_result49);
                    return true;
                case 51:
                    String _result50 = getMemMonitor();
                    reply.writeNoException();
                    reply.writeString(_result50);
                    return true;
                case 52:
                    int _result51 = getOswapVersion();
                    reply.writeNoException();
                    reply.writeInt(_result51);
                    return true;
                case 53:
                    String _result52 = getUfsSignalRecordUpload();
                    reply.writeNoException();
                    reply.writeString(_result52);
                    return true;
                case 54:
                    int _result53 = getUfsplusHpbStatus();
                    reply.writeNoException();
                    reply.writeInt(_result53);
                    return true;
                case 55:
                    int _result54 = getUfsplusTwStatus();
                    reply.writeNoException();
                    reply.writeInt(_result54);
                    return true;
                case 56:
                    String _result55 = getVmallocDebug();
                    reply.writeNoException();
                    reply.writeString(_result55);
                    return true;
                case 57:
                    String _result56 = getVmallocHashCal();
                    reply.writeNoException();
                    reply.writeString(_result56);
                    return true;
                case 58:
                    String _result57 = getVmallocUsed();
                    reply.writeNoException();
                    reply.writeString(_result57);
                    return true;
                case 59:
                    String _result58 = getallocwait();
                    reply.writeNoException();
                    reply.writeString(_result58);
                    return true;
                case 60:
                    String _result59 = getdstate();
                    reply.writeNoException();
                    reply.writeString(_result59);
                    return true;
                case 61:
                    String _result60 = getfsyncwait();
                    reply.writeNoException();
                    reply.writeString(_result60);
                    return true;
                case 62:
                    String _result61 = getionwait();
                    reply.writeNoException();
                    reply.writeString(_result61);
                    return true;
                case 63:
                    String _result62 = getiowait();
                    reply.writeNoException();
                    reply.writeString(_result62);
                    return true;
                case 64:
                    String _result63 = getschedlatency();
                    reply.writeNoException();
                    reply.writeString(_result63);
                    return true;
                case 65:
                    int _arg013 = data.readInt();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    String _result64 = hybridswap_memcg_para_read(_arg013, _arg14);
                    reply.writeNoException();
                    reply.writeString(_result64);
                    return true;
                case 66:
                    int _arg014 = data.readInt();
                    String _arg15 = data.readString();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    int _result65 = hybridswap_memcg_para_write(_arg014, _arg15, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result65);
                    return true;
                case 67:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result66 = hybridswap_zram_para_read(_arg015);
                    reply.writeNoException();
                    reply.writeString(_result66);
                    return true;
                case 68:
                    int _arg016 = data.readInt();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    int _result67 = hybridswap_zram_para_write(_arg016, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result67);
                    return true;
                case 69:
                    boolean _result68 = isJankTaskTrackEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result68);
                    return true;
                case 70:
                    int _arg017 = data.readInt();
                    int _arg17 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result69 = perProcessMemReadahead(_arg017, _arg17, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 71:
                    int _arg018 = data.readInt();
                    int _arg18 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result70 = perProcessMemReclaim(_arg018, _arg18, _arg24);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 72:
                    String _result71 = readCallStack();
                    reply.writeNoException();
                    reply.writeString(_result71);
                    return true;
                case 73:
                    String _result72 = readClmEnable();
                    reply.writeNoException();
                    reply.writeString(_result72);
                    return true;
                case 74:
                    String _result73 = readClmHighLoadAll();
                    reply.writeNoException();
                    reply.writeString(_result73);
                    return true;
                case 75:
                    String _result74 = readClmHighLoadGrp();
                    reply.writeNoException();
                    reply.writeString(_result74);
                    return true;
                case 76:
                    String _result75 = readClmLowLoadGrp();
                    reply.writeNoException();
                    reply.writeString(_result75);
                    return true;
                case 77:
                    String _result76 = readCpuTaskstats();
                    reply.writeNoException();
                    reply.writeString(_result76);
                    return true;
                case 78:
                    String _result77 = readDBacktrace();
                    reply.writeNoException();
                    reply.writeString(_result77);
                    return true;
                case 79:
                    String _result78 = readDConvert();
                    reply.writeNoException();
                    reply.writeString(_result78);
                    return true;
                case 80:
                    String _result79 = readFgFreqsThreshold();
                    reply.writeNoException();
                    reply.writeString(_result79);
                    return true;
                case 81:
                    String _result80 = readIOBacktrace();
                    reply.writeNoException();
                    reply.writeString(_result80);
                    return true;
                case 82:
                    String _arg019 = data.readString();
                    data.enforceNoDataAvail();
                    String _result81 = readIomonitorInfo(_arg019);
                    reply.writeNoException();
                    reply.writeString(_result81);
                    return true;
                case 83:
                    String _result82 = readJankCpuIndicator();
                    reply.writeNoException();
                    reply.writeString(_result82);
                    return true;
                case 84:
                    String _result83 = readJankCpuInfo();
                    reply.writeNoException();
                    reply.writeString(_result83);
                    return true;
                case 85:
                    String _result84 = readJankCpuInfoSig();
                    reply.writeNoException();
                    reply.writeString(_result84);
                    return true;
                case 86:
                    String _result85 = readJankCpuLoad();
                    reply.writeNoException();
                    reply.writeString(_result85);
                    return true;
                case 87:
                    String _result86 = readJankCpuLoad32();
                    reply.writeNoException();
                    reply.writeString(_result86);
                    return true;
                case 88:
                    String _result87 = readJankCpuLoad32Scale();
                    reply.writeNoException();
                    reply.writeString(_result87);
                    return true;
                case 89:
                    String _result88 = readJankTaskTrack();
                    reply.writeNoException();
                    reply.writeString(_result88);
                    return true;
                case 90:
                    int _arg020 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result89 = readJankTaskTrackByPid(_arg020);
                    reply.writeNoException();
                    reply.writeString(_result89);
                    return true;
                case 91:
                    String _result90 = readJankVersion();
                    reply.writeNoException();
                    reply.writeString(_result90);
                    return true;
                case 92:
                    String _result91 = readKmallocDebugCreate();
                    reply.writeNoException();
                    reply.writeString(_result91);
                    return true;
                case 93:
                    String _result92 = readLimitTable();
                    reply.writeNoException();
                    reply.writeString(_result92);
                    return true;
                case 94:
                    String _result93 = readMemleakDetectThread();
                    reply.writeNoException();
                    reply.writeString(_result93);
                    return true;
                case 95:
                    int[] _arg021 = data.createIntArray();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    ProcMemStatRet _result94 = readMemoryByPids(_arg021, _arg19);
                    reply.writeNoException();
                    reply.writeTypedObject(_result94, 1);
                    return true;
                case 96:
                    int[] _arg022 = data.createIntArray();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    ProcMemStatRet _result95 = readMemoryByUids(_arg022, _arg110);
                    reply.writeNoException();
                    reply.writeTypedObject(_result95, 1);
                    return true;
                case 97:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    String _result96 = readNandswapProc(_arg023);
                    reply.writeNoException();
                    reply.writeString(_result96);
                    return true;
                case 98:
                    String _result97 = readNormalizeRealTime();
                    reply.writeNoException();
                    reply.writeString(_result97);
                    return true;
                case 99:
                    String _result98 = readNormalizeRunningTime();
                    reply.writeNoException();
                    reply.writeString(_result98);
                    return true;
                case 100:
                    int _arg024 = data.readInt();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result99 = readOplusReserve3(_arg024, _arg111);
                    reply.writeNoException();
                    reply.writeString(_result99);
                    return true;
                case 101:
                    OsvelteVersionRet _result100 = readOsvelteVersion();
                    reply.writeNoException();
                    reply.writeTypedObject(_result100, 1);
                    return true;
                case 102:
                    String _result101 = readPidsSet();
                    reply.writeNoException();
                    reply.writeString(_result101);
                    return true;
                case 103:
                    String _result102 = readRealTime();
                    reply.writeNoException();
                    reply.writeString(_result102);
                    return true;
                case 104:
                    String _result103 = readRunningTime();
                    reply.writeNoException();
                    reply.writeString(_result103);
                    return true;
                case 105:
                    String _result104 = readSchedInfoThreshold();
                    reply.writeNoException();
                    reply.writeString(_result104);
                    return true;
                case 106:
                    String _result105 = readSgeFreqInfo();
                    reply.writeNoException();
                    reply.writeString(_result105);
                    return true;
                case 107:
                    String _result106 = readSgeInfo();
                    reply.writeNoException();
                    reply.writeString(_result106);
                    return true;
                case 108:
                    String _arg025 = data.readString();
                    String _arg112 = data.readString();
                    String _arg25 = data.readString();
                    data.enforceNoDataAvail();
                    String _result107 = readStorageFeature(_arg025, _arg112, _arg25);
                    reply.writeNoException();
                    reply.writeString(_result107);
                    return true;
                case 109:
                    String _arg026 = data.readString();
                    data.enforceNoDataAvail();
                    String _result108 = readTargetProcess(_arg026);
                    reply.writeNoException();
                    reply.writeString(_result108);
                    return true;
                case 110:
                    String _result109 = readTaskCpustatsEnable();
                    reply.writeNoException();
                    reply.writeString(_result109);
                    return true;
                case 111:
                    String _result110 = readTaskSchedInfo();
                    reply.writeNoException();
                    reply.writeString(_result110);
                    return true;
                case 112:
                    String _result111 = readTidsSet();
                    reply.writeNoException();
                    reply.writeString(_result111);
                    return true;
                case 113:
                    int _arg027 = data.readInt();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result112 = readUxTaskTrack(_arg027, _arg113);
                    reply.writeNoException();
                    reply.writeString(_result112);
                    return true;
                case 114:
                    String _result113 = readVaFeature();
                    reply.writeNoException();
                    reply.writeString(_result113);
                    return true;
                case 115:
                    String _result114 = readVersion();
                    reply.writeNoException();
                    reply.writeString(_result114);
                    return true;
                case 116:
                    int _arg028 = data.readInt();
                    int _arg114 = data.readInt();
                    data.enforceNoDataAvail();
                    removeTaskTrackPid(_arg028, _arg114);
                    return true;
                case 117:
                    String _arg029 = data.readString();
                    data.enforceNoDataAvail();
                    int _result115 = searchAcmNomediaDirName(_arg029);
                    reply.writeNoException();
                    reply.writeInt(_result115);
                    return true;
                case 118:
                    int _arg030 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result116 = setAcmOpstat(_arg030);
                    reply.writeNoException();
                    reply.writeInt(_result116);
                    return true;
                case 119:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result117 = setDamonReclaimColdTime(_arg031);
                    reply.writeNoException();
                    reply.writeInt(_result117);
                    return true;
                case 120:
                    int _arg032 = data.readInt();
                    int _arg115 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result118 = setDamonReclaimMonitoring(_arg032, _arg115);
                    reply.writeNoException();
                    reply.writeInt(_result118);
                    return true;
                case 121:
                    int _arg033 = data.readInt();
                    int _arg116 = data.readInt();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result119 = setDamonReclaimQuota(_arg033, _arg116, _arg26);
                    reply.writeNoException();
                    reply.writeInt(_result119);
                    return true;
                case 122:
                    int _arg034 = data.readInt();
                    int _arg117 = data.readInt();
                    int _arg27 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result120 = setDamonReclaimWmarks(_arg034, _arg117, _arg27, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result120);
                    return true;
                case 123:
                    String _arg035 = data.readString();
                    data.enforceNoDataAvail();
                    setFgUids(_arg035);
                    return true;
                case 124:
                    String _arg036 = data.readString();
                    data.enforceNoDataAvail();
                    setFrameRate(_arg036);
                    return true;
                case 125:
                    String _arg037 = data.readString();
                    String _arg118 = data.readString();
                    data.enforceNoDataAvail();
                    setImFlag(_arg037, _arg118);
                    return true;
                case 126:
                    String _arg038 = data.readString();
                    data.enforceNoDataAvail();
                    int _result121 = setProcessReclaim(_arg038);
                    reply.writeNoException();
                    reply.writeInt(_result121);
                    return true;
                case 127:
                    String _arg039 = data.readString();
                    data.enforceNoDataAvail();
                    setSchedAssistImptTask(_arg039);
                    return true;
                case 128:
                    String _arg040 = data.readString();
                    data.enforceNoDataAvail();
                    setSchedAssistScene(_arg040);
                    return true;
                case 129:
                    String _arg041 = data.readString();
                    data.enforceNoDataAvail();
                    setSlideboost(_arg041);
                    return true;
                case 130:
                    String _arg042 = data.readString();
                    data.enforceNoDataAvail();
                    int _result122 = setTpdID(_arg042);
                    reply.writeNoException();
                    reply.writeInt(_result122);
                    return true;
                case 131:
                    String _arg043 = data.readString();
                    data.enforceNoDataAvail();
                    int _result123 = setTpdSerialParams(_arg043);
                    reply.writeNoException();
                    reply.writeInt(_result123);
                    return true;
                case 132:
                    String _arg044 = data.readString();
                    data.enforceNoDataAvail();
                    writeClmEnable(_arg044);
                    return true;
                case 133:
                    String _arg045 = data.readString();
                    data.enforceNoDataAvail();
                    writeClmHighLoadAll(_arg045);
                    return true;
                case 134:
                    String _arg046 = data.readString();
                    data.enforceNoDataAvail();
                    writeClmHighLoadGrp(_arg046);
                    return true;
                case 135:
                    String _arg047 = data.readString();
                    data.enforceNoDataAvail();
                    writeClmLowLoadGrp(_arg047);
                    return true;
                case 136:
                    String _arg048 = data.readString();
                    data.enforceNoDataAvail();
                    writeDBacktrace(_arg048);
                    return true;
                case 137:
                    String _arg049 = data.readString();
                    data.enforceNoDataAvail();
                    writeFgFreqsThreshold(_arg049);
                    return true;
                case 138:
                    String _arg050 = data.readString();
                    data.enforceNoDataAvail();
                    writeIOBacktrace(_arg050);
                    return true;
                case 139:
                    boolean _arg051 = data.readBoolean();
                    data.enforceNoDataAvail();
                    writeJankTaskTrackEnable(_arg051);
                    return true;
                case 140:
                    int _arg052 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result124 = writeKmallocDebugCreate(_arg052);
                    reply.writeNoException();
                    reply.writeInt(_result124);
                    return true;
                case 141:
                    String _arg053 = data.readString();
                    data.enforceNoDataAvail();
                    int _result125 = writeKmallocDebugCreateWithType(_arg053);
                    reply.writeNoException();
                    reply.writeInt(_result125);
                    return true;
                case 142:
                    String _arg054 = data.readString();
                    data.enforceNoDataAvail();
                    int _result126 = writeMemMonitor(_arg054);
                    reply.writeNoException();
                    reply.writeInt(_result126);
                    return true;
                case 143:
                    int _arg055 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result127 = writeMemleakDetectThread(_arg055);
                    reply.writeNoException();
                    reply.writeInt(_result127);
                    return true;
                case 144:
                    String _arg056 = data.readString();
                    data.enforceNoDataAvail();
                    int _result128 = writeMonitorStatus(_arg056);
                    reply.writeNoException();
                    reply.writeInt(_result128);
                    return true;
                case 145:
                    String _arg057 = data.readString();
                    String _arg119 = data.readString();
                    data.enforceNoDataAvail();
                    int _result129 = writeNandswapProc(_arg057, _arg119);
                    reply.writeNoException();
                    reply.writeInt(_result129);
                    return true;
                case 146:
                    int _arg058 = data.readInt();
                    int _arg120 = data.readInt();
                    String _arg28 = data.readString();
                    data.enforceNoDataAvail();
                    int _result130 = writeOplusReserve3(_arg058, _arg120, _arg28);
                    reply.writeNoException();
                    reply.writeInt(_result130);
                    return true;
                case 147:
                    String _arg059 = data.readString();
                    data.enforceNoDataAvail();
                    writePidsSet(_arg059);
                    return true;
                case 148:
                    String _arg060 = data.readString();
                    data.enforceNoDataAvail();
                    writeSchedInfoThreshold(_arg060);
                    return true;
                case 149:
                    String _arg061 = data.readString();
                    String _arg121 = data.readString();
                    String _arg29 = data.readString();
                    String _arg32 = data.readString();
                    data.enforceNoDataAvail();
                    int _result131 = writeStorageFeature(_arg061, _arg121, _arg29, _arg32);
                    reply.writeNoException();
                    reply.writeInt(_result131);
                    return true;
                case 150:
                    String _arg062 = data.readString();
                    data.enforceNoDataAvail();
                    writeTaskSchedInfo(_arg062);
                    return true;
                case 151:
                    String _arg063 = data.readString();
                    data.enforceNoDataAvail();
                    writeTidsSet(_arg063);
                    return true;
                case 152:
                    String _arg064 = data.readString();
                    String _arg122 = data.readString();
                    String _arg210 = data.readString();
                    data.enforceNoDataAvail();
                    int _result132 = writeUxState(_arg064, _arg122, _arg210);
                    reply.writeNoException();
                    reply.writeInt(_result132);
                    return true;
                case 153:
                    int _arg065 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result133 = writeVaFeature(_arg065);
                    reply.writeNoException();
                    reply.writeInt(_result133);
                    return true;
                case 154:
                    String _arg066 = data.readString();
                    int[] _arg123 = data.createIntArray();
                    data.enforceNoDataAvail();
                    int _result134 = setFreqGoverner(_arg066, _arg123);
                    reply.writeNoException();
                    reply.writeInt(_result134);
                    return true;
                case 155:
                    String _arg067 = data.readString();
                    data.enforceNoDataAvail();
                    int _result135 = enableAudioPerf(_arg067);
                    reply.writeNoException();
                    reply.writeInt(_result135);
                    return true;
                case 156:
                    String _arg068 = data.readString();
                    data.enforceNoDataAvail();
                    int _result136 = writeTmemoryMemory(_arg068);
                    reply.writeNoException();
                    reply.writeInt(_result136);
                    return true;
                case 157:
                    int _arg069 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result137 = writeTmemorySwitch(_arg069);
                    reply.writeNoException();
                    reply.writeInt(_result137);
                    return true;
                case 158:
                    int _arg070 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result138 = writeTmemoryFlushBusy(_arg070);
                    reply.writeNoException();
                    reply.writeInt(_result138);
                    return true;
                case 159:
                    int _arg071 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result139 = writeTmemoryFlushIdle(_arg071);
                    reply.writeNoException();
                    reply.writeInt(_result139);
                    return true;
                case 160:
                    int _arg072 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result140 = writeTmemoryCapacity(_arg072);
                    reply.writeNoException();
                    reply.writeInt(_result140);
                    return true;
                case 161:
                    int _arg073 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result141 = writeTmemoryHighWaterRatio(_arg073);
                    reply.writeNoException();
                    reply.writeInt(_result141);
                    return true;
                case 162:
                    String _result142 = readTmemorySysdirtypages();
                    reply.writeNoException();
                    reply.writeString(_result142);
                    return true;
                case 163:
                    String _result143 = readTmemoryDirtypages();
                    reply.writeNoException();
                    reply.writeString(_result143);
                    return true;
                case 164:
                    String _result144 = readTmemoryErrorStat();
                    reply.writeNoException();
                    reply.writeString(_result144);
                    return true;
                case 165:
                    String _result145 = readTmemoryIoLatency();
                    reply.writeNoException();
                    reply.writeString(_result145);
                    return true;
                case 166:
                    int _arg074 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result146 = getClmThreshold(_arg074);
                    reply.writeNoException();
                    reply.writeString(_result146);
                    return true;
                case 167:
                    String _result147 = getClmMuxSwitch();
                    reply.writeNoException();
                    reply.writeString(_result147);
                    return true;
                case 168:
                    String _arg075 = data.readString();
                    int _arg124 = data.readInt();
                    data.enforceNoDataAvail();
                    setClmThreshold(_arg075, _arg124);
                    return true;
                case 169:
                    String _arg076 = data.readString();
                    data.enforceNoDataAvail();
                    setClmMuxSwitch(_arg076);
                    return true;
                case 170:
                    String _arg077 = data.readString();
                    boolean _arg125 = data.readBoolean();
                    boolean _arg211 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result148 = setWakeSeedThread(_arg077, _arg125, _arg211);
                    reply.writeNoException();
                    reply.writeInt(_result148);
                    return true;
                case 171:
                    String _arg078 = data.readString();
                    int _arg126 = data.readInt();
                    data.enforceNoDataAvail();
                    TaskWakeInfo _result149 = getWakeThreadsAffinityOrdered(_arg078, _arg126);
                    reply.writeNoException();
                    reply.writeTypedObject(_result149, 1);
                    return true;
                case 172:
                    String _arg079 = data.readString();
                    String _arg127 = data.readString();
                    data.enforceNoDataAvail();
                    setExtSchedProp(_arg079, _arg127);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IPerformance {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int addAcmDirName(String dirname, long flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(dirname);
                    _data.writeLong(flag);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method addAcmDirName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int addAcmNomediaDirName(String dirname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(dirname);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method addAcmNomediaDirName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int addAcmPkgName(String pkgname, long flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(pkgname);
                    _data.writeLong(flag);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method addAcmPkgName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int addTaskTrackPid(int group, int pid, boolean clear) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(group);
                    _data.writeInt(pid);
                    _data.writeBoolean(clear);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method addTaskTrackPid is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void clearTaskTrackGroup(int group) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(group);
                    boolean _status = this.mRemote.transact(5, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method clearTaskTrackGroup is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int delAcmDirName(String dirname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(dirname);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method delAcmDirName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int delAcmNomediaDirName(String dirname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(dirname);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method delAcmNomediaDirName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int delAcmPkgName(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(pkgname);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method delAcmPkgName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableDamonReclaim() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableDamonReclaim is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableKmallocDebug() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(10, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableKmallocDebug is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableMultiThreadOptimize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(11, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableMultiThreadOptimize is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableProcessReclaim() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(12, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableProcessReclaim is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableTaskCpustats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(13, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableTaskCpustats is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableTaskPlacementDecision() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(14, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableTaskPlacementDecision is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int disableVmallocDebug() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(15, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableVmallocDebug is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableDamonReclaim() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(16, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableDamonReclaim is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableKmallocDebug() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(17, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableKmallocDebug is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableMultiThreadOptimize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(18, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableMultiThreadOptimize is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableProcessReclaim() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(19, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableProcessReclaim is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableTaskCpustats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(20, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableTaskCpustats is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableTaskPlacementDecision() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(21, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableTaskPlacementDecision is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableVmallocDebug() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(22, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableVmallocDebug is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int existMemMonitor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(23, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method existMemMonitor is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public long getAcmDirFlag(String dirname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(dirname);
                    boolean _status = this.mRemote.transact(24, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getAcmDirFlag is unimplemented.");
                    }
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int getAcmOpstat() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(25, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getAcmOpstat is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public long getAcmPkgFlag(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(pkgname);
                    boolean _status = this.mRemote.transact(26, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getAcmPkgFlag is unimplemented.");
                    }
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getDdrResidency() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(27, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getDdrResidency is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getDevinfoUfsInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(28, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getDevinfoUfsInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getDevinfoDDRInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(29, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getDevinfoDDRInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getDevinfoUfsVersionInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(30, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getDevinfoUfsVersionInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getExt4FragScore(String devpath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(devpath);
                    boolean _status = this.mRemote.transact(31, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getExt4FragScore is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getExt4FreefragInfo(String devpath) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(devpath);
                    boolean _status = this.mRemote.transact(32, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getExt4FreefragInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getF2fsMovedBlks() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(33, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getF2fsMovedBlks is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIAllocWait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(34, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIAllocWait is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getHICpuInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(35, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHICpuInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getHICpuLoading() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(36, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHICpuLoading is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIDState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(37, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIDState is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIEmcdrvIowait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(38, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIEmcdrvIowait is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIFsyncWait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(39, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIFsyncWait is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIIonWait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(40, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIIonWait is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIIowait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(41, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIIowait is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIIowaitHung() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(42, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIIowaitHung is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIKswapdLoading() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(43, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIKswapdLoading is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHISchedLatency() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(44, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHISchedLatency is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIScmCall() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(45, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIScmCall is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcReqHal getHIUfsFeature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(46, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getHIUfsFeature is unimplemented.");
                    }
                    _reply.readException();
                    ProcReqHal _result = (ProcReqHal) _reply.readTypedObject(ProcReqHal.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int getKernelVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(47, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getKernelVersion is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getKmallocDebug() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(48, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getKmallocDebug is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getKmallocOrigin() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(49, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getKmallocOrigin is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getKmallocUsed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(50, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getKmallocUsed is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getMemMonitor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(51, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getMemMonitor is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int getOswapVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(52, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getOswapVersion is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getUfsSignalRecordUpload() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(53, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getUfsSignalRecordUpload is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int getUfsplusHpbStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(54, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getUfsplusHpbStatus is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int getUfsplusTwStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(55, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getUfsplusTwStatus is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getVmallocDebug() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(56, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getVmallocDebug is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getVmallocHashCal() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(57, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getVmallocHashCal is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getVmallocUsed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(58, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getVmallocUsed is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getallocwait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(59, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getallocwait is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getdstate() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(60, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getdstate is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getfsyncwait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(61, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getfsyncwait is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getionwait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(62, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getionwait is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getiowait() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(63, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getiowait is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getschedlatency() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(64, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getschedlatency is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String hybridswap_memcg_para_read(int action, String cgroup) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeString(cgroup);
                    boolean _status = this.mRemote.transact(65, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hybridswap_memcg_para_read is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int hybridswap_memcg_para_write(int action, String cgroup, String str) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeString(cgroup);
                    _data.writeString(str);
                    boolean _status = this.mRemote.transact(66, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hybridswap_memcg_para_write is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String hybridswap_zram_para_read(int action) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(action);
                    boolean _status = this.mRemote.transact(67, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hybridswap_zram_para_read is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int hybridswap_zram_para_write(int action, String str) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeString(str);
                    boolean _status = this.mRemote.transact(68, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method hybridswap_zram_para_write is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public boolean isJankTaskTrackEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(69, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method isJankTaskTrackEnable is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int perProcessMemReadahead(int uid, int pid, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeInt(type);
                    boolean _status = this.mRemote.transact(70, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method perProcessMemReadahead is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int perProcessMemReclaim(int uid, int pid, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeInt(type);
                    boolean _status = this.mRemote.transact(71, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method perProcessMemReclaim is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readCallStack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(72, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readCallStack is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readClmEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(73, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readClmEnable is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readClmHighLoadAll() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(74, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readClmHighLoadAll is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readClmHighLoadGrp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(75, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readClmHighLoadGrp is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readClmLowLoadGrp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(76, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readClmLowLoadGrp is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readCpuTaskstats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(77, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readCpuTaskstats is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readDBacktrace() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(78, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readDBacktrace is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readDConvert() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(79, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readDConvert is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readFgFreqsThreshold() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(80, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readFgFreqsThreshold is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readIOBacktrace() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(81, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readIOBacktrace is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readIomonitorInfo(String procname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(procname);
                    boolean _status = this.mRemote.transact(82, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readIomonitorInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankCpuIndicator() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(83, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankCpuIndicator is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankCpuInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(84, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankCpuInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankCpuInfoSig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(85, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankCpuInfoSig is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankCpuLoad() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(86, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankCpuLoad is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankCpuLoad32() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(87, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankCpuLoad32 is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankCpuLoad32Scale() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(88, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankCpuLoad32Scale is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankTaskTrack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(89, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankTaskTrack is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankTaskTrackByPid(int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(pid);
                    boolean _status = this.mRemote.transact(90, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankTaskTrackByPid is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readJankVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(91, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readJankVersion is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readKmallocDebugCreate() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(92, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readKmallocDebugCreate is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readLimitTable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(93, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readLimitTable is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readMemleakDetectThread() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(94, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readMemleakDetectThread is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcMemStatRet readMemoryByPids(int[] pids, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeInt(flags);
                    boolean _status = this.mRemote.transact(95, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readMemoryByPids is unimplemented.");
                    }
                    _reply.readException();
                    ProcMemStatRet _result = (ProcMemStatRet) _reply.readTypedObject(ProcMemStatRet.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public ProcMemStatRet readMemoryByUids(int[] uids, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeIntArray(uids);
                    _data.writeInt(flags);
                    boolean _status = this.mRemote.transact(96, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readMemoryByUids is unimplemented.");
                    }
                    _reply.readException();
                    ProcMemStatRet _result = (ProcMemStatRet) _reply.readTypedObject(ProcMemStatRet.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readNandswapProc(String inProc) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(inProc);
                    boolean _status = this.mRemote.transact(97, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readNandswapProc is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readNormalizeRealTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(98, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readNormalizeRealTime is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readNormalizeRunningTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(99, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readNormalizeRunningTime is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readOplusReserve3(int offset, int len) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(offset);
                    _data.writeInt(len);
                    boolean _status = this.mRemote.transact(100, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readOplusReserve3 is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public OsvelteVersionRet readOsvelteVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(101, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readOsvelteVersion is unimplemented.");
                    }
                    _reply.readException();
                    OsvelteVersionRet _result = (OsvelteVersionRet) _reply.readTypedObject(OsvelteVersionRet.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readPidsSet() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(102, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readPidsSet is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readRealTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(103, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readRealTime is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readRunningTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(104, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readRunningTime is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readSchedInfoThreshold() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(105, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readSchedInfoThreshold is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readSgeFreqInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(106, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readSgeFreqInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readSgeInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(107, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readSgeInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readStorageFeature(String name, String addr, String isMulti) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(addr);
                    _data.writeString(isMulti);
                    boolean _status = this.mRemote.transact(108, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readStorageFeature is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTargetProcess(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(109, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTargetProcess is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTaskCpustatsEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(110, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTaskCpustatsEnable is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTaskSchedInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(111, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTaskSchedInfo is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTidsSet() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(112, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTidsSet is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readUxTaskTrack(int uPid, int rPid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(uPid);
                    _data.writeInt(rPid);
                    boolean _status = this.mRemote.transact(113, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readUxTaskTrack is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readVaFeature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(114, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readVaFeature is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(115, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readVersion is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void removeTaskTrackPid(int group, int pid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(group);
                    _data.writeInt(pid);
                    boolean _status = this.mRemote.transact(116, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method removeTaskTrackPid is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int searchAcmNomediaDirName(String dirname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(dirname);
                    boolean _status = this.mRemote.transact(117, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method searchAcmNomediaDirName is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setAcmOpstat(int flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(flag);
                    boolean _status = this.mRemote.transact(118, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setAcmOpstat is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setDamonReclaimColdTime(int cold_time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(cold_time);
                    boolean _status = this.mRemote.transact(119, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setDamonReclaimColdTime is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setDamonReclaimMonitoring(int sample, int aggr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(sample);
                    _data.writeInt(aggr);
                    boolean _status = this.mRemote.transact(120, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setDamonReclaimMonitoring is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setDamonReclaimQuota(int quota_ms, int quota_sz, int reset_interval) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(quota_ms);
                    _data.writeInt(quota_sz);
                    _data.writeInt(reset_interval);
                    boolean _status = this.mRemote.transact(121, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setDamonReclaimQuota is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setDamonReclaimWmarks(int metric, int high, int mid, int low) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(metric);
                    _data.writeInt(high);
                    _data.writeInt(mid);
                    _data.writeInt(low);
                    boolean _status = this.mRemote.transact(122, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setDamonReclaimWmarks is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setFgUids(String fg_uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(fg_uid);
                    boolean _status = this.mRemote.transact(123, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setFgUids is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setFrameRate(String frame_rate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(frame_rate);
                    boolean _status = this.mRemote.transact(124, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setFrameRate is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setImFlag(String pid, String im_flag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(pid);
                    _data.writeString(im_flag);
                    boolean _status = this.mRemote.transact(125, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setImFlag is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setProcessReclaim(String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(info);
                    boolean _status = this.mRemote.transact(126, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setProcessReclaim is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setSchedAssistImptTask(String impt_info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(impt_info);
                    boolean _status = this.mRemote.transact(127, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setSchedAssistImptTask is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setSchedAssistScene(String scene_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(scene_id);
                    boolean _status = this.mRemote.transact(128, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setSchedAssistScene is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setSlideboost(String boost) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(boost);
                    boolean _status = this.mRemote.transact(129, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setSlideboost is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setTpdID(String param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(param);
                    boolean _status = this.mRemote.transact(130, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setTpdID is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setTpdSerialParams(String params) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(params);
                    boolean _status = this.mRemote.transact(131, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setTpdSerialParams is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeClmEnable(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(132, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeClmEnable is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeClmHighLoadAll(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(133, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeClmHighLoadAll is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeClmHighLoadGrp(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(134, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeClmHighLoadGrp is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeClmLowLoadGrp(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(135, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeClmLowLoadGrp is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeDBacktrace(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(136, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeDBacktrace is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeFgFreqsThreshold(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(137, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeFgFreqsThreshold is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeIOBacktrace(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(138, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeIOBacktrace is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeJankTaskTrackEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeBoolean(enable);
                    boolean _status = this.mRemote.transact(139, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeJankTaskTrackEnable is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeKmallocDebugCreate(int kcreate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(kcreate);
                    boolean _status = this.mRemote.transact(140, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeKmallocDebugCreate is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeKmallocDebugCreateWithType(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(type);
                    boolean _status = this.mRemote.transact(141, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeKmallocDebugCreateWithType is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeMemMonitor(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(142, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeMemMonitor is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeMemleakDetectThread(int memdect) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(memdect);
                    boolean _status = this.mRemote.transact(143, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeMemleakDetectThread is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeMonitorStatus(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(144, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeMonitorStatus is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeNandswapProc(String inProc, String cmd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(inProc);
                    _data.writeString(cmd);
                    boolean _status = this.mRemote.transact(145, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeNandswapProc is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeOplusReserve3(int offset, int len, String info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(offset);
                    _data.writeInt(len);
                    _data.writeString(info);
                    boolean _status = this.mRemote.transact(146, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeOplusReserve3 is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writePidsSet(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(147, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writePidsSet is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeSchedInfoThreshold(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(148, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeSchedInfoThreshold is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeStorageFeature(String name, String addr, String isMulti, String cmd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(addr);
                    _data.writeString(isMulti);
                    _data.writeString(cmd);
                    boolean _status = this.mRemote.transact(149, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeStorageFeature is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeTaskSchedInfo(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(150, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeTaskSchedInfo is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void writeTidsSet(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(151, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method writeTidsSet is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeUxState(String ux_state, String pid, String tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(ux_state);
                    _data.writeString(pid);
                    _data.writeString(tid);
                    boolean _status = this.mRemote.transact(152, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeUxState is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeVaFeature(int vafeature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(vafeature);
                    boolean _status = this.mRemote.transact(153, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeVaFeature is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setFreqGoverner(String gov_name, int[] clusters) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(gov_name);
                    _data.writeIntArray(clusters);
                    boolean _status = this.mRemote.transact(154, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setFreqGoverner is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int enableAudioPerf(String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(value);
                    boolean _status = this.mRemote.transact(155, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableAudioPerf is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeTmemoryMemory(String str) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(str);
                    boolean _status = this.mRemote.transact(156, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeTmemoryMemory is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeTmemorySwitch(int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(param);
                    boolean _status = this.mRemote.transact(157, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeTmemorySwitch is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeTmemoryFlushBusy(int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(param);
                    boolean _status = this.mRemote.transact(158, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeTmemoryFlushBusy is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeTmemoryFlushIdle(int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(param);
                    boolean _status = this.mRemote.transact(159, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeTmemoryFlushIdle is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeTmemoryCapacity(int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(param);
                    boolean _status = this.mRemote.transact(160, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeTmemoryCapacity is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int writeTmemoryHighWaterRatio(int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(param);
                    boolean _status = this.mRemote.transact(161, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeTmemoryHighWaterRatio is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTmemorySysdirtypages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(162, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTmemorySysdirtypages is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTmemoryDirtypages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(163, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTmemoryDirtypages is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTmemoryErrorStat() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(164, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTmemoryErrorStat is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String readTmemoryIoLatency() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(165, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readTmemoryIoLatency is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getClmThreshold(int threshold_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(threshold_id);
                    boolean _status = this.mRemote.transact(166, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getClmThreshold is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public String getClmMuxSwitch() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(167, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getClmMuxSwitch is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setClmThreshold(String buffer, int threshold_id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    _data.writeInt(threshold_id);
                    boolean _status = this.mRemote.transact(168, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setClmThreshold is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setClmMuxSwitch(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(169, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setClmMuxSwitch is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int setWakeSeedThread(String tid, boolean identify_type, boolean inUid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(tid);
                    _data.writeBoolean(identify_type);
                    _data.writeBoolean(inUid);
                    boolean _status = this.mRemote.transact(170, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setWakeSeedThread is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public TaskWakeInfo getWakeThreadsAffinityOrdered(String handle, int size) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(handle);
                    _data.writeInt(size);
                    boolean _status = this.mRemote.transact(171, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getWakeThreadsAffinityOrdered is unimplemented.");
                    }
                    _reply.readException();
                    TaskWakeInfo _result = (TaskWakeInfo) _reply.readTypedObject(TaskWakeInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public void setExtSchedProp(String pid, String prop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(pid);
                    _data.writeString(prop);
                    boolean _status = this.mRemote.transact(172, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method setExtSchedProp is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public int getInterfaceVersion() throws RemoteException {
                if (this.mCachedVersion == -1) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(16777215, data, reply, 0);
                        reply.readException();
                        this.mCachedVersion = reply.readInt();
                    } finally {
                        reply.recycle();
                        data.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // vendor.oplus.hardware.performance.IPerformance
            public synchronized String getInterfaceHash() throws RemoteException {
                if ("-1".equals(this.mCachedHash)) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceHash, data, reply, 0);
                        reply.readException();
                        this.mCachedHash = reply.readString();
                        reply.recycle();
                        data.recycle();
                    } catch (Throwable th) {
                        reply.recycle();
                        data.recycle();
                        throw th;
                    }
                }
                return this.mCachedHash;
            }
        }
    }
}
