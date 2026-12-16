package android.os;

import android.os.IBinder;
import android.telecom.Logging.Session;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import vendor.oplus.hardware.stability.oplus_project.IOplusProject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class ProjectManager {
    public static final int PMIC_ID_MAX = 7;
    public static final int PMIC_ID_MIN = 0;
    private static final String TAG = "ProjectManager";
    public static final int THEIA_NODE_ID_BLACK_SWITCH = 3;
    public static final int THEIA_NODE_ID_BRIGHT_SWITCH = 4;
    public static final int THEIA_NODE_ID_MONITOR_PARAM = 1;
    public static final int THEIA_NODE_ID_POWERKEY_REPORT = 2;
    private static IOplusProject sProjectService = null;

    private static IOplusProject getProjectService() {
        if (sProjectService == null) {
            try {
                sProjectService = IOplusProject.Stub.asInterface(ServiceManager.getService("vendor.oplus.hardware.stability.oplus_project.IOplusProject/default"));
                sProjectService.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: android.os.ProjectManager$$ExternalSyntheticLambda0
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        ProjectManager.lambda$getProjectService$0();
                    }
                }, 0);
                Log.i(TAG, "GetProject() : " + getProject() + ", GetPcbVersion() : " + getPcbVersion() + ", GetOperatorName() : " + getOperatorName() + ", GetRFType() : " + getRFType() + ", GetEngVersion() : " + getEngVersion());
            } catch (Exception e) {
                Log.e(TAG, "Failed to get oplus project hal service", e);
            }
        }
        return sProjectService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$getProjectService$0() {
        Log.e(TAG, "Emmm, I died :(");
        sProjectService = null;
    }

    public static int getProject() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_project();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get_project() failed.", e);
            return 0;
        }
    }

    public static int getPcbVersion() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_pcb_version();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get_pcb_version() failed.", e);
            return 0;
        }
    }

    public static int getOperatorName() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_operator_name();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get_operator_name() failed.", e);
            return 0;
        }
    }

    public static int getRFType() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_rf_type();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get_rf_type() failed.", e);
            return 0;
        }
    }

    public static int getEngVersion() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_eng_version();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "get_eng_version() failed.", e);
            return 0;
        }
    }

    public static String getPoffReason() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_poff_reason();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get_poff_reason() failed.", e);
            return null;
        }
    }

    public static String getPonReason() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_pon_reason();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get_pon_reason() failed.", e);
            return null;
        }
    }

    public static String getOcpReason() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_ocp();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get_ocp() failed.", e);
            return null;
        }
    }

    public static int getFtmMode() {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.get_ftmmode();
            }
            return -1;
        } catch (RemoteException e) {
            Log.e(TAG, "get_ftmmode()() failed.", e);
            return -1;
        }
    }

    public static String readTheiaNode(int theiaNodeId) {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.read_theia_node(theiaNodeId);
            }
            return "";
        } catch (RemoteException e) {
            Log.e(TAG, "read_theia_proc() failed.", e);
            return "";
        }
    }

    public static boolean writeTheiaNode(int theiaNodeId, String data) {
        try {
            IOplusProject service = getProjectService();
            if (service == null) {
                return false;
            }
            boolean result = service.write_theia_node(theiaNodeId, data);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "read_theia_proc() failed.", e);
            return false;
        }
    }

    public static boolean setShutdownDetect(String data) {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.set_shutdown_detect(data);
            }
            return false;
        } catch (RemoteException e) {
            Log.e(TAG, "setShutdownDetect() failed.", e);
            return false;
        }
    }

    public static boolean setOpBoot(String data) {
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                return service.set_opboot(data);
            }
            return false;
        } catch (RemoteException e) {
            Log.e(TAG, "set_opboot() failed.", e);
            return false;
        }
    }

    public static String getHungtask() {
        try {
            IOplusProject service = getProjectService();
            if (service != null && !service.get_hungtask().equals("no_task")) {
                return service.get_hungtask();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "get_hungtask() failed.", e);
            return null;
        }
    }

    public static Map<String, String> getPmicStatus() {
        IOplusProject service;
        String smode;
        Map<String, String> mPmicStatusMap = new HashMap<>();
        try {
            IOplusProject service2 = getProjectService();
            if (service2 != null) {
                int pmicid = 0;
                String smode2 = "0x0";
                String smode3 = "0x0";
                while (pmicid >= 0 && pmicid <= 7) {
                    String mPoffStr = service2.get_opluspoff_reason(pmicid);
                    String mPonStr = service2.get_opluspon_reason(pmicid);
                    String mOcpStr = service2.get_oplusocp_status(pmicid);
                    if ("NULL".equals(mPoffStr)) {
                        service = service2;
                        smode = smode3;
                    } else {
                        String[] mPMICPoffReason = mPoffStr.split("\\|");
                        String mPMICId = "PMIC" + mPMICPoffReason[1];
                        String mPMICL1Poffcode = mPMICPoffReason[2];
                        String mPMICL2Poffcode = mPMICPoffReason[3];
                        String mPMICPoffStr = mPMICPoffReason[4];
                        service = service2;
                        smode = smode3;
                        mPmicStatusMap.put(mPMICId + "_L1_poffcode", mPMICL1Poffcode);
                        mPmicStatusMap.put(mPMICId + "_L2_poffcode", mPMICL2Poffcode);
                        mPmicStatusMap.put(mPMICId + "_poff", mPMICPoffStr);
                        Log.v(TAG, mPMICId + "_L1_poffcode=" + mPMICL1Poffcode + " " + mPMICId + "_L2_poffcode=" + mPMICL2Poffcode + " " + mPMICId + "_poff=" + mPMICPoffStr);
                    }
                    if (!"NULL".equals(mPonStr)) {
                        String[] mPMICPonReason = mPonStr.split("\\|");
                        String mPMICId2 = "PMIC" + mPMICPonReason[1];
                        String mPMICPoncode = mPMICPonReason[2];
                        String mPMICPonStr = mPMICPonReason[3];
                        mPmicStatusMap.put(mPMICId2 + "_poncode", mPMICPoncode);
                        mPmicStatusMap.put(mPMICId2 + "_pon", mPMICPonStr);
                        Log.v(TAG, mPMICId2 + "_poncode=" + mPMICPoncode + " " + mPMICId2 + "_pon=" + mPMICPonStr);
                    }
                    if (!"NULL".equals(mOcpStr)) {
                        String[] mPMICOcpStatus = mOcpStr.split("\\|");
                        String mPMICId3 = "PMIC" + mPMICOcpStatus[1];
                        String mOcpStatus = mPMICOcpStatus[2];
                        mPmicStatusMap.put(mPMICId3 + "_ocp", mOcpStatus);
                        Log.v(TAG, mPMICId3 + "_ocp=" + mOcpStatus);
                    }
                    pmicid++;
                    service2 = service;
                    smode3 = smode;
                }
                String pwkts = SystemProperties.get("persist.sys.oplus.longpwkts");
                String shipmode = SystemProperties.get("persist.sys.shipmode.shutdown");
                if (pwkts != null && !pwkts.isEmpty() && shipmode.equals("1")) {
                    smode2 = "0x3";
                } else if (shipmode.equals("1")) {
                    smode2 = "0x2";
                } else if (pwkts != null && !pwkts.isEmpty()) {
                    smode2 = "0x1";
                }
                mPmicStatusMap.put("PMIC->smode", smode2);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "get pmic status() failed.", e);
        }
        return mPmicStatusMap;
    }

    public static Map<String, String> getPmicStatusforMTK() {
        String smode = "0x0";
        Map<String, String> pmicStatusMap = new HashMap<>();
        try {
            IOplusProject service = getProjectService();
            if (service != null) {
                String pmicMonitorStr = service.get_pmic_info();
                String[] spiltPmicMonitor = pmicMonitorStr.split("\\r?\\n");
                for (String pmicMonitorLine : spiltPmicMonitor) {
                    if (pmicMonitorLine.indexOf("pon_reason") == -1 && pmicMonitorLine.indexOf("poff_reason") == -1 && pmicMonitorLine.indexOf("poff_reason2") == -1) {
                        if (pmicMonitorLine.indexOf("pg_sdn_sts0") == -1 && pmicMonitorLine.indexOf("pg_sdn_sts1") == -1) {
                            if (pmicMonitorLine.indexOf("oc_sdn_sts0") == -1 && pmicMonitorLine.indexOf("oc_sdn_sts1") == -1) {
                                if (pmicMonitorLine.indexOf("sts_spmi_seq_off") != -1) {
                                    String[] mtkPmicMonitorInfo = pmicMonitorLine.split("\\|");
                                    String mtkPmicType = mtkPmicMonitorInfo[0];
                                    String mtkPmicTypeTime = mtkPmicMonitorInfo[1];
                                    String mtkPmicTypeValue = mtkPmicMonitorInfo[2];
                                    pmicStatusMap.put(mtkPmicType + Session.SESSION_SEPARATION_CHAR_CHILD + mtkPmicTypeTime, mtkPmicTypeValue);
                                }
                            }
                            String[] mtkPmicMonitorInfo2 = pmicMonitorLine.split("\\|");
                            String mtkPmicType2 = mtkPmicMonitorInfo2[0];
                            String mtkPmicTypeTime2 = mtkPmicMonitorInfo2[1];
                            String mtkPmicTypeValue2 = mtkPmicMonitorInfo2[2];
                            pmicStatusMap.put(mtkPmicType2 + Session.SESSION_SEPARATION_CHAR_CHILD + mtkPmicTypeTime2, mtkPmicTypeValue2);
                        }
                        String[] mtkPmicMonitorInfo3 = pmicMonitorLine.split("\\|");
                        String mtkPmicType3 = mtkPmicMonitorInfo3[0];
                        String mtkPmicTypeTime3 = mtkPmicMonitorInfo3[1];
                        String mtkPmicTypeValue3 = mtkPmicMonitorInfo3[2];
                        pmicStatusMap.put(mtkPmicType3 + Session.SESSION_SEPARATION_CHAR_CHILD + mtkPmicTypeTime3, mtkPmicTypeValue3);
                    }
                    String[] mtkPmicMonitorInfo4 = pmicMonitorLine.split("\\|");
                    String mtkPmicType4 = mtkPmicMonitorInfo4[0];
                    String mtkPmicTypeTime4 = mtkPmicMonitorInfo4[1];
                    String mtkPmicTypeValue4 = mtkPmicMonitorInfo4[2];
                    pmicStatusMap.put(mtkPmicType4 + Session.SESSION_SEPARATION_CHAR_CHILD + mtkPmicTypeTime4, mtkPmicTypeValue4);
                }
                String pwkts = SystemProperties.get("persist.sys.oplus.longpwkts");
                String shipmode = SystemProperties.get("persist.sys.shipmode.shutdown");
                if (pwkts != null && !pwkts.isEmpty() && shipmode.equals("1")) {
                    smode = "0x3";
                } else if (shipmode.equals("1")) {
                    smode = "0x2";
                } else if (pwkts != null && !pwkts.isEmpty()) {
                    smode = "0x1";
                }
                pmicStatusMap.put("PMIC->smode", smode);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "get pmic status() failed.", e);
        }
        return pmicStatusMap;
    }
}
