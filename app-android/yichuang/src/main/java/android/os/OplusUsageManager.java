package android.os;

import android.os.IOplusUsageService;
import android.util.Log;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class OplusUsageManager {
    private static final boolean DEBUG = true;
    private static final boolean DEBUG_E = true;
    private static final boolean DEBUG_W = true;
    public static final String SERVICE_NAME = "usage";
    public static final String TAG = "OplusUsageManager";
    private static OplusUsageManager mInstance = null;
    private IOplusUsageService mOplusUsageService;

    private OplusUsageManager() {
        this.mOplusUsageService = null;
        IBinder serviceBinder = ServiceManager.getService(SERVICE_NAME);
        this.mOplusUsageService = IOplusUsageService.Stub.asInterface(serviceBinder);
    }

    public static OplusUsageManager getOplusUsageManager() {
        if (mInstance == null) {
            mInstance = new OplusUsageManager();
        }
        return mInstance;
    }

    public void testSaveSomeData(int dataType, String dataContent) {
        if (this.mOplusUsageService != null) {
            try {
                this.mOplusUsageService.testSaveSomeData(dataType, dataContent);
                return;
            } catch (RemoteException exce) {
                Log.e(TAG, "testSaveSomeData failed!", exce);
                return;
            }
        }
        Log.w(TAG, "testSaveSomeData:service not publish!");
    }

    public void triggerComponentInfoQuery(String token) {
        if (this.mOplusUsageService != null) {
            try {
                this.mOplusUsageService.triggerComponentInfoQuery(token);
                return;
            } catch (RemoteException exce) {
                Log.e(TAG, "triggerComponentInfoQuery failed!", exce);
                return;
            }
        }
        Log.w(TAG, "triggerComponentInfoQuery: service not publish!");
    }

    public void notifySnQueryCompleted(Bundle snQueryResult) {
        if (this.mOplusUsageService != null) {
            try {
                this.mOplusUsageService.notifySnQueryCompleted(snQueryResult);
                return;
            } catch (RemoteException exce) {
                Log.e(TAG, "notifySnQueryCompleted failed!", exce);
                return;
            }
        }
        Log.w(TAG, "notifySnQueryCompleted: service not publish!");
    }

    public Bundle getComponentSerialNumber() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getComponentSerialNumber();
            } catch (RemoteException exce) {
                Log.e(TAG, "getComponentSerialNumber failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getComponentSerialNumber: service not publish!");
        return null;
    }

    public List<String> getHistoryBootTime() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getHistoryBootTime();
            } catch (RemoteException exce) {
                Log.e(TAG, "getHistoryBootTime failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getHistoryBootTime:service not publish!");
        return null;
    }

    public List<String> getHistoryImeiNO() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getHistoryImeiNO();
            } catch (RemoteException exce) {
                Log.e(TAG, "getHistoryImeiNO failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getHistoryImeiNO:service not publish!");
        return null;
    }

    public List<String> getOriginalSimcardData() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getOriginalSimcardData();
            } catch (RemoteException exce) {
                Log.e(TAG, "getOriginalImeiMeidNO failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getOriginalImeiMeidNO:service not publish!");
        return null;
    }

    public List<String> getHistoryPcbaNO() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getHistoryPcbaNO();
            } catch (RemoteException exce) {
                Log.e(TAG, "getHistoryPcbaNO failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getHistoryPcbaNO:service not publish!");
        return null;
    }

    public int getAppUsageHistoryRecordCount() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getAppUsageHistoryRecordCount();
            } catch (RemoteException exce) {
                Log.e(TAG, "getAppUsageHistoryRecordCount failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getAppUsageHistoryRecordCount:service not publish!");
        return 0;
    }

    public List<String> getAppUsageHistoryRecords(int startIndex, int endIndex) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getAppUsageHistoryRecords(startIndex, endIndex);
            } catch (RemoteException exce) {
                Log.e(TAG, "getAppUsageHistoryRecords failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getAppUsageHistoryRecords:service not publish!");
        return null;
    }

    public List<String> getAppUsageCountHistoryRecords(int startIndex, int endIndex) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getAppUsageCountHistoryRecords(startIndex, endIndex);
            } catch (RemoteException exce) {
                Log.e(TAG, "getAppUsageCountHistoryRecords failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getAppUsageCountHistoryRecords:service not publish!");
        return null;
    }

    public List<String> getDialCountHistoryRecords(int startIndex, int endIndex) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getDialCountHistoryRecords(startIndex, endIndex);
            } catch (RemoteException exce) {
                Log.e(TAG, "getDialCountHistoryRecords failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getDialCountHistoryRecords:service not publish!");
        return null;
    }

    public boolean writeAppUsageHistoryRecord(String appName, String dateTime) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.writeAppUsageHistoryRecord(appName, dateTime);
            } catch (RemoteException exce) {
                Log.e(TAG, "getAppUsageHistoryRecords failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "getAppUsageHistoryRecords:service not publish!");
        return false;
    }

    public int getHistoryCountOfSendedMsg() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getHistoryCountOfSendedMsg();
            } catch (RemoteException exce) {
                Log.e(TAG, "getHistoryCountOfSendedMsg failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getHistoryCountOfSendedMsg:service not publish!");
        return 0;
    }

    public int getHistoryCountOfReceivedMsg() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getHistoryCountOfReceivedMsg();
            } catch (RemoteException exce) {
                Log.e(TAG, "getHistoryCountOfReceivedMsg failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getHistoryCountOfReceivedMsg:service not publish!");
        return 0;
    }

    public boolean accumulateHistoryCountOfSendedMsg(int newCountIncrease) {
        if (newCountIncrease <= 0) {
            Log.w(TAG, "accumulateHistoryCountOfSendedMsg:illegal param!");
            return false;
        }
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.accumulateHistoryCountOfSendedMsg(newCountIncrease);
            } catch (RemoteException exce) {
                Log.e(TAG, "accumulateHistoryCountOfSendedMsg failed!", exce);
            }
        } else {
            Log.w(TAG, "accumulateHistoryCountOfSendedMsg:service not publish!");
        }
        return false;
    }

    public boolean accumulateHistoryCountOfReceivedMsg(int newCountIncrease) {
        if (newCountIncrease <= 0) {
            Log.w(TAG, "accumulateHistoryCountOfReceivedMsg:illegal param!");
            return false;
        }
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.accumulateHistoryCountOfReceivedMsg(newCountIncrease);
            } catch (RemoteException exce) {
                Log.e(TAG, "accumulateHistoryCountOfReceivedMsg failed!", exce);
            }
        } else {
            Log.w(TAG, "accumulateHistoryCountOfReceivedMsg:service not publish!");
        }
        return false;
    }

    public int getDialOutDuration() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getDialOutDuration();
            } catch (RemoteException exce) {
                Log.e(TAG, "getDialOutDuration failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getDialOutDuration:service not publish!");
        return 0;
    }

    public int getInComingCallDuration() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getInComingCallDuration();
            } catch (RemoteException exce) {
                Log.e(TAG, "getInComingCallDuration failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getInComingCallDuration:service not publish!");
        return 0;
    }

    public boolean accumulateDialOutDuration(int durationInMinute) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.accumulateDialOutDuration(durationInMinute);
            } catch (RemoteException exce) {
                Log.e(TAG, "accumulateDialOutDuration failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "accumulateDialOutDuration:service not publish!");
        return false;
    }

    public boolean accumulateInComingCallDuration(int durationInMinute) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.accumulateInComingCallDuration(durationInMinute);
            } catch (RemoteException exce) {
                Log.e(TAG, "accumulateInComingCallDuration failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "accumulateInComingCallDuration:service not publish!");
        return false;
    }

    public int getHistoryRecordsCountOfPhoneCalls() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getHistoryRecordsCountOfPhoneCalls();
            } catch (RemoteException exce) {
                Log.e(TAG, "getHistoryRecordsCountOfPhoneCalls failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getHistoryRecordsCountOfPhoneCalls:service not publish!");
        return 0;
    }

    public List<String> getPhoneCallHistoryRecords(int startIndex, int endIndex) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getPhoneCallHistoryRecords(startIndex, endIndex);
            } catch (RemoteException exce) {
                Log.e(TAG, "getPhoneCallHistoryRecords failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getPhoneCallHistoryRecords:service not publish!");
        return null;
    }

    public boolean writePhoneCallHistoryRecord(String phoneNoStr, String dateTime) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.writePhoneCallHistoryRecord(phoneNoStr, dateTime);
            } catch (RemoteException exce) {
                Log.e(TAG, "writePhoneCallHistoryRecord failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "writePhoneCallHistoryRecord:service not publish!");
        return false;
    }

    public boolean updateMaxChargeCurrent(int current) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.updateMaxChargeCurrent(current);
            } catch (RemoteException exce) {
                Log.e(TAG, "updateMaxChargeCurrent failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "updateMaxChargeCurrent:service not publish!");
        return false;
    }

    public boolean updateMaxChargeTemperature(int temp) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.updateMaxChargeCurrent(temp);
            } catch (RemoteException exce) {
                Log.e(TAG, "updateMaxChargeTemperature failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "updateMaxChargeTemperature:service not publish!");
        return false;
    }

    public boolean updateMinChargeTemperature(int temp) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.updateMinChargeTemperature(temp);
            } catch (RemoteException exce) {
                Log.e(TAG, "updateMinChargeTemperature failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "updateMinChargeTemperature:service not publish!");
        return false;
    }

    public int getMaxChargeCurrent() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getMaxChargeCurrent();
            } catch (RemoteException exce) {
                Log.e(TAG, "getMaxChargeCurrent failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getMaxChargeCurrent:service not publish!");
        return 0;
    }

    public int getMaxChargeTemperature() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getMaxChargeTemperature();
            } catch (RemoteException exce) {
                Log.e(TAG, "getMaxChargeTemperature failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getMaxChargeTemperature:service not publish!");
        return 0;
    }

    public int getMinChargeTemperature() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getMinChargeTemperature();
            } catch (RemoteException exce) {
                Log.e(TAG, "getMinChargeTemperature failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getMinChargeTemperature:service not publish!");
        return 0;
    }

    public byte[] engineerReadDevBlock(String partion, int offset, int count) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.engineerReadDevBlock(partion, offset, count);
            } catch (RemoteException exce) {
                Log.e(TAG, "engineerReadDevBlock failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "engineerReadDevBlock:service not publish!");
        return null;
    }

    public int engineerWriteDevBlock(String partion, byte[] content, int offset) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.engineerWriteDevBlock(partion, content, offset);
            } catch (RemoteException exce) {
                Log.e(TAG, "engineerWriteDevBlock failed!", exce);
                return -1;
            }
        }
        Log.w(TAG, "engineerWriteDevBlock:service not publish!");
        return -1;
    }

    public String getDownloadStatusString(int part) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getDownloadStatusString(part);
            } catch (RemoteException exce) {
                Log.e(TAG, "getDownloadStatusString failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getDownloadStatusString:service not publish!");
        return null;
    }

    public String loadSecrecyConfig() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.loadSecrecyConfig();
            } catch (RemoteException exce) {
                Log.e(TAG, "loadSecrecyConfig failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "loadSecrecyConfig:service not publish!");
        return null;
    }

    public int saveSecrecyConfig(String content) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.saveSecrecyConfig(content);
            } catch (RemoteException exce) {
                Log.e(TAG, "saveSecrecyConfig failed!", exce);
                return -1;
            }
        }
        Log.w(TAG, "saveSecrecyConfig:service not publish!");
        return -1;
    }

    public boolean setProductLineLastTestFlag(int flag) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.setProductLineLastTestFlag(flag);
            } catch (RemoteException exce) {
                Log.e(TAG, "setProductLineLastTestFlag failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "setProductLineLastTestFlag:service not publish!");
        return false;
    }

    public int getProductLineLastTestFlag() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getProductLineLastTestFlag();
            } catch (RemoteException exce) {
                Log.e(TAG, "getProductLineLastTestFlag failed!", exce);
                return -1;
            }
        }
        Log.w(TAG, "getProductLineLastTestFlag:service not publish!");
        return -1;
    }

    public boolean recordApkDeleteEvent(String deleteAppPkgName, String callerAppPkgName, String dateTime) {
        if (deleteAppPkgName == null || deleteAppPkgName.isEmpty()) {
            Log.w(TAG, "recordApkDeleteEvent:deleteAppPkgName empty!");
            return false;
        }
        if (callerAppPkgName == null || callerAppPkgName.isEmpty()) {
            Log.w(TAG, "recordApkDeleteEvent:callerAppPkgName empty!");
            return false;
        }
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.recordApkDeleteEvent(deleteAppPkgName, callerAppPkgName, dateTime);
            } catch (RemoteException exce) {
                Log.e(TAG, "recordApkDeleteEvent failed!", exce);
            }
        } else {
            Log.w(TAG, "recordApkDeleteEvent:service not publish!");
        }
        return false;
    }

    public int getApkDeleteEventRecordCount() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getApkDeleteEventRecordCount();
            } catch (RemoteException exce) {
                Log.e(TAG, "getApkDeleteEventRecordCount failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getApkDeleteEventRecordCount:service not publish!");
        return 0;
    }

    public List<String> getApkDeleteEventRecords(int startIndex, int endIndex) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getApkDeleteEventRecords(startIndex, endIndex);
            } catch (RemoteException exce) {
                Log.e(TAG, "getApkDeleteEventRecords failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getApkDeleteEventRecords:service not publish!");
        return null;
    }

    public boolean recordApkInstallEvent(String installAppPkgName, String callerAppPkgName, String dateTime) {
        if (installAppPkgName == null || installAppPkgName.isEmpty()) {
            Log.w(TAG, "recordApkInstallEvent:deleteAppPkgName empty!");
            return false;
        }
        if (callerAppPkgName == null || callerAppPkgName.isEmpty()) {
            Log.w(TAG, "recordApkInstallEvent:callerAppPkgName empty!");
            return false;
        }
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.recordApkInstallEvent(installAppPkgName, callerAppPkgName, dateTime);
            } catch (RemoteException exce) {
                Log.e(TAG, "recordApkInstallEvent failed!", exce);
            }
        } else {
            Log.w(TAG, "recordApkInstallEvent:service not publish!");
        }
        return false;
    }

    public int getApkInstallEventRecordCount() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getApkInstallEventRecordCount();
            } catch (RemoteException exce) {
                Log.e(TAG, "getApkInstallEventRecordCount failed!", exce);
                return 0;
            }
        }
        Log.w(TAG, "getApkInstallEventRecordCount:service not publish!");
        return 0;
    }

    public List<String> getApkInstallEventRecords(int startIndex, int endIndex) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getApkInstallEventRecords(startIndex, endIndex);
            } catch (RemoteException exce) {
                Log.e(TAG, "getApkInstallEventRecords failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getApkInstallEventRecords:service not publish!");
        return null;
    }

    public boolean recordMcsConnectID(String connectID) {
        if (connectID == null || connectID.isEmpty()) {
            Log.w(TAG, "recordMcsConnectID:connectID empty!");
            return false;
        }
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.recordMcsConnectID(connectID);
            } catch (RemoteException exce) {
                Log.e(TAG, "recordMcsConnectID failed!", exce);
            }
        } else {
            Log.w(TAG, "recordMcsConnectID:service not publish!");
        }
        return false;
    }

    public String getMcsConnectID() {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getMcsConnectID();
            } catch (RemoteException exce) {
                Log.e(TAG, "getMcsConnectID failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "getMcsConnectID:service not publish!");
        return null;
    }

    public int getFileSize(String path) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.getFileSize(path);
            } catch (RemoteException exce) {
                Log.e(TAG, "getFileSize failed!", exce);
                return -1;
            }
        }
        Log.w(TAG, "getFileSize:service not publish!");
        return -1;
    }

    public byte[] readOplusFile(String path, int startPosition, int length) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.readOplusFile(path, startPosition, length);
            } catch (RemoteException exce) {
                Log.e(TAG, "readOplusFile failed!", exce);
                return null;
            }
        }
        Log.w(TAG, "readOplusFile:service not publish!");
        return null;
    }

    public int saveOplusFile(int fileMax, String path, int offset, boolean append, int length, byte[] data) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.saveOplusFile(fileMax, path, offset, append, length, data);
            } catch (RemoteException exce) {
                Log.e(TAG, "saveOplusFile failed!", exce);
                return -1;
            }
        }
        Log.w(TAG, "saveOplusFile:service not publish!");
        return -1;
    }

    public int saveEntireOplusFile(String sourcePath, String targetPath, boolean deleteSource) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.saveEntireOplusFile(sourcePath, targetPath, deleteSource);
            } catch (RemoteException exce) {
                Log.e(TAG, "saveEntireOplusFile failed!", exce);
                return -1;
            }
        }
        Log.w(TAG, "saveEntireOplusFile:service not publish!");
        return -1;
    }

    public boolean readEntireOplusFile(String sourcePath, String targetPath, boolean deleteSource) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.readEntireOplusFile(sourcePath, targetPath, deleteSource);
            } catch (RemoteException exce) {
                Log.e(TAG, "readEntireOplusFile failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "readEntireOplusFile:service not publish!");
        return false;
    }

    public boolean deleteOplusFile(String filePath) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.deleteOplusFile(filePath);
            } catch (RemoteException exce) {
                Log.e(TAG, "deleteOplusFile failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "deleteOplusFile:service not publish!");
        return false;
    }

    public boolean deleteOplusDir(String dirPath) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.deleteOplusDir(dirPath);
            } catch (RemoteException exce) {
                Log.e(TAG, "deleteOplusDir failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "deleteOplusDir:service not publish!");
        return false;
    }

    public boolean saveEntireOplusDir(String sourceDir, String targetDir, boolean deleteSource) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.saveEntireOplusDir(sourceDir, targetDir, deleteSource);
            } catch (RemoteException exce) {
                Log.e(TAG, "saveEntireOplusDir failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "saveEntireOplusDir:service not publish!");
        return false;
    }

    public boolean readEntireOplusDir(String sourceDir, String targetDir, boolean deleteSource) {
        if (this.mOplusUsageService != null) {
            try {
                return this.mOplusUsageService.readEntireOplusDir(sourceDir, targetDir, deleteSource);
            } catch (RemoteException exce) {
                Log.e(TAG, "saveEntireOplusDir failed!", exce);
                return false;
            }
        }
        Log.w(TAG, "saveEntireOplusDir:service not publish!");
        return false;
    }
}
