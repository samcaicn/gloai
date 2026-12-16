package android.os;

import android.os.IGuardElfThermalControl;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBatteryManager {
    public static final String ACTION_ADDITIONAL_BATTERY_CHANGED = "android.intent.action.ADDITIONAL_BATTERY_CHANGED";
    public static final String EXTRA_BATTERY_CHG_BALANCE_TYPE = "battery_charge_balance_type";
    public static final String EXTRA_BATTERY_CURRENT = "batterycurrent";
    public static final String EXTRA_BATTERY_MIN_VOLTAGE_TYPE = "battery_min_voltage_type";
    public static final String EXTRA_BATTERY_NOTIFY_CODE = "notifycode";
    public static final String EXTRA_BATTERY_NOW_VOLTAGE_TYPE = "battery_now_voltage_type";
    public static final String EXTRA_BATTERY_QUIET_THERM_TYPE = "battery_quiet_therm_type";
    public static final String EXTRA_BATTERY_REALTIME_CAPATICAL = "realtime_capatical";
    public static final String EXTRA_BATTERY_SOC_JUMP = "soc_jump";
    public static final String EXTRA_BMS_HEATING_STATUS = "bms_heating_status";
    public static final String EXTRA_CHARGER_TECHNOLOGY = "chargertechnology";
    public static final String EXTRA_CHARGER_VOLTAGE = "chargervoltage";
    public static final String EXTRA_CHARGE_FAST_CHARGER = "chargefastcharger";
    public static final String EXTRA_CHARGE_PLUGGED = "chargeplugged";
    public static final String EXTRA_CHG_WATTAGE = "chargewattage";
    public static final String EXTRA_ENVIRONMENT_TEMP_TYPE = "environment_temp_type";
    public static final String EXTRA_FAST_CHG_TYPE = "fast_chg_type";
    public static final String EXTRA_OTG_ONLINE = "otgonline";
    public static final String EXTRA_PPS_CHG_MODE = "pps_chg_mode";
    public static final int EXTRA_SLOW_CHARGE_DISABLE = 0;
    public static final int EXTRA_SLOW_CHARGE_ENABLE = 1;
    public static final String EXTRA_USER_DISABLE = "user_disable";
    public static final String EXTRA_USER_ENABLE = "user_enable";
    public static final String EXTRA_WIRELESS_DEVIATED_CHG_TYPE = "wireless_deviated_chg_type";
    public static final String EXTRA_WIRELESS_FAST_CHG_TYPE = "wireless_fast_chg_type";
    public static final String EXTRA_WIRELESS_REVERSE_CHG_TYPE = "wireless_reverse_chg_type";
    public static final int FAST_CHARGER_TECHNOLOGY = 1;
    public static final int NORMAL_CHARGER_TECHNOLOGY = 0;
    public static final int STATUS_BMS_HEATING_ACTIVE = 1;
    public static final int STATUS_BMS_HEATING_DONE = 2;
    public static final int STATUS_BMS_HEATING_INACTIVE = 0;
    public static final int STATUS_BMS_HEATING_QUIT = 3;
    private static final String TAG = "OplusBatteryManager";
    public static final int TURN_OFF_FUEL_GUAGE_BUIRD_POINT = 5;
    public static final int TURN_ON_FUEL_GUAGE_BUIRD_POINT = 4;
    private IGuardElfThermalControl mBaseBatteryService;

    private void getBatteryDataService() {
        IBinder binder = ServiceManager.getService("guardelfthermalcontrol");
        if (binder == null) {
            Slog.d(TAG, "service guardelfthermalcontrol is null");
        } else if (this.mBaseBatteryService != IGuardElfThermalControl.Stub.asInterface(binder)) {
            this.mBaseBatteryService = IGuardElfThermalControl.Stub.asInterface(binder);
        }
    }

    public void setChargingLevel(String data, String name) {
        IBinder binder = ServiceManager.getService("guardelfthermalcontrol");
        if (binder == null) {
            Slog.d(TAG, "service guardelfthermalcontrol is null");
        } else if (this.mBaseBatteryService != IGuardElfThermalControl.Stub.asInterface(binder)) {
            this.mBaseBatteryService = IGuardElfThermalControl.Stub.asInterface(binder);
        }
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "service guardelfthermalcontrol is null");
            return;
        }
        try {
            this.mBaseBatteryService.setChargeLevel(data, name);
            Slog.d(TAG, "set charge value = " + data);
        } catch (RemoteException e) {
            Slog.e(TAG, e.toString());
        }
    }

    public boolean isCameraOn() {
        IBinder binder = ServiceManager.getService("guardelfthermalcontrol");
        if (binder == null) {
            Slog.d(TAG, "service guardelfthermalcontrol is null");
        } else if (this.mBaseBatteryService != IGuardElfThermalControl.Stub.asInterface(binder)) {
            this.mBaseBatteryService = IGuardElfThermalControl.Stub.asInterface(binder);
        }
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "service guardelfthermalcontrol is null");
            return false;
        }
        try {
            boolean isCameraWorking = this.mBaseBatteryService.isCameraOn();
            return isCameraWorking;
        } catch (RemoteException e) {
            Slog.e(TAG, e.toString());
            return false;
        }
    }

    public float getBeginDecimal() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return 0.0f;
        }
        try {
            float beginDecimal = this.mBaseBatteryService.getBeginDecimal();
            return beginDecimal;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return 0.0f;
        }
    }

    public float getEndDecimal() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return 0.0f;
        }
        try {
            float endDecimal = this.mBaseBatteryService.getEndDecimal();
            return endDecimal;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return 0.0f;
        }
    }

    public int getPsyOtgOnline() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int otgOnline = this.mBaseBatteryService.getPsyOtgOnline();
            return otgOnline;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getPsyBatteryHmac() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int batteryHmac = this.mBaseBatteryService.getPsyBatteryHmac();
            return batteryHmac;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getChargerTechnology() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return 0;
        }
        try {
            int chargerTechnology = this.mBaseBatteryService.getChargerTechnology();
            return chargerTechnology;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return 0;
        }
    }

    public int getWirelessPenPresent() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int wirelessPenPresent = this.mBaseBatteryService.getWirelessPenPresent();
            return wirelessPenPresent;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public void setWirelessPenSoc(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return;
        }
        try {
            this.mBaseBatteryService.setWirelessPenSoc(data);
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
    }

    public void setWirelessTXEnable(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return;
        }
        try {
            this.mBaseBatteryService.setWirelessTXEnable(data);
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
    }

    public String getWirelessTXEnable() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return null;
        }
        try {
            String wirelessEnable = this.mBaseBatteryService.getWirelessTXEnable();
            return wirelessEnable;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return null;
        }
    }

    public void setWirelessUserSleepMode(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return;
        }
        try {
            this.mBaseBatteryService.setWirelessUserSleepMode(data);
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
    }

    public int getWirelessUserSleepMode() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int silentMode = this.mBaseBatteryService.getWirelessUserSleepMode();
            return silentMode;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public void setPsyMmiChgEn(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return;
        }
        try {
            this.mBaseBatteryService.setPsyMmiChgEn(data);
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
    }

    public int getPsyBatteryRm() {
        getBatteryDataService();
        int result = -1;
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            result = this.mBaseBatteryService.getPsyBatteryRm();
            Slog.d(TAG, "getPsyBatteryRm: " + result);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return result;
        }
    }

    public int getWiredOtgOnline() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "smOplusBatteryService is null");
            return -1;
        }
        try {
            int wiredOtgOnline = this.mBaseBatteryService.getWiredOtgOnline();
            return wiredOtgOnline;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getPsyBatteryNotify() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "smOplusBatteryService is null");
            return -1;
        }
        try {
            int psyBatteryNotify = this.mBaseBatteryService.getPsyBatteryNotify();
            return psyBatteryNotify;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getWirelessAdapterPower() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int wirelessAdapterPower = this.mBaseBatteryService.getWirelessAdapterPower();
            return wirelessAdapterPower;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getSmartChgMode() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getSmartChgMode = this.mBaseBatteryService.getSmartChgMode();
            return getSmartChgMode;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setSmartChgMode(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int setSmartChgMode = this.mBaseBatteryService.setSmartChgMode(data);
            return setSmartChgMode;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getBattPPSChgIng() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getBattPPSChgIng = this.mBaseBatteryService.getBattPPSChgIng();
            return getBattPPSChgIng;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getBattPPSChgPower() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getBattPPSChgPower = this.mBaseBatteryService.getBattPPSChgPower();
            return getBattPPSChgPower;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getCustomSelectChgMode() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getCustomSelectChgMode = this.mBaseBatteryService.getCustomSelectChgMode();
            return getCustomSelectChgMode;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setCustomSelectChgMode(int mode, boolean enable) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int setCustomSelectChgMode = this.mBaseBatteryService.setCustomSelectChgMode(mode, enable);
            return setCustomSelectChgMode;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getPsyChargeTech() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getPsyChargeTech = this.mBaseBatteryService.getPsyChargeTech();
            return getPsyChargeTech;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setSmartCoolDown(int coolDown, int normalCoolDown, String pkgName) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int setSmartCoolDown = this.mBaseBatteryService.setSmartCoolDown(coolDown, normalCoolDown, pkgName);
            return setSmartCoolDown;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public String getQuickModeGain() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return null;
        }
        try {
            String getQuickModeGain = this.mBaseBatteryService.getQuickModeGain();
            return getQuickModeGain;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return "";
        }
    }

    public int getBmsHeatingStatus() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getBmsHeatingStatus = this.mBaseBatteryService.getBmsHeatingStatus();
            return getBmsHeatingStatus;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int getUIsohValue() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int getUIsohValue = this.mBaseBatteryService.getUIsohValue();
            return getUIsohValue;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public String getReserveSocDebug() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return null;
        }
        try {
            String reserveSocDebug = this.mBaseBatteryService.getReserveSocDebug();
            return reserveSocDebug;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return "";
        }
    }

    public int setReserveSocDebug(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.setReserveSocDebug(data);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setWlsThirdPartitionInfo(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.setWlsThirdPartitionInfo(data);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setChargerCycle(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int setChargerCycle = this.mBaseBatteryService.setChargerCycle(data);
            return setChargerCycle;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int nightstandby(int status) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.nightstandby(status);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setChgOlcConfig(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        int result = -1;
        try {
            result = this.mBaseBatteryService.setChgOlcConfig(data);
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
        if (result > 0) {
            return 0;
        }
        return result;
    }

    public int setSuperEnduranceStatus(boolean status) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        int result = -1;
        try {
            result = this.mBaseBatteryService.setSuperEnduranceStatus(String.valueOf(status ? 1 : 0));
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
        if (result > 0) {
            return 0;
        }
        return result;
    }

    public int setSuperEnduranceCount(int count) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        int result = -1;
        try {
            result = this.mBaseBatteryService.setSuperEnduranceCount(String.valueOf(count));
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
        if (result > 0) {
            return 0;
        }
        return result;
    }

    public int setPsySlowChgEnable(int percent, int wattage, int status) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.setPsySlowChgEnable(percent, wattage, status);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setBatteryLogPush(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        int result = -1;
        try {
            result = this.mBaseBatteryService.setBatteryLogPush(data);
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
        }
        if (result > 0) {
            return 0;
        }
        return result;
    }

    public int getChargingModeInGsmCall() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.getChargingModeInGsmCall();
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setChargingModeInGsmCall(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.setChargingModeInGsmCall(data);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setTbattPwrOff(int data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int setTbattPwrOff = this.mBaseBatteryService.setTbattPwrOff(String.valueOf(data));
            return setTbattPwrOff;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setChgRusConfig(String data) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.setChgRusConfig(data);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public int setChgConfig(int flag, String extra, int callerName) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return -1;
        }
        try {
            int result = this.mBaseBatteryService.setChgConfig(flag, extra, callerName);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return -1;
        }
    }

    public String getChgConfig(int flag, String extra, int callerName) {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return "-1";
        }
        try {
            String result = this.mBaseBatteryService.getChgConfig(flag, extra, callerName);
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return "-1";
        }
    }

    public String getDecimalData() {
        getBatteryDataService();
        if (this.mBaseBatteryService == null) {
            Slog.d(TAG, "mOplusBatteryService is null");
            return "-1";
        }
        try {
            String result = this.mBaseBatteryService.getDecimalData();
            return result;
        } catch (Exception e) {
            Slog.e(TAG, "err = " + e.toString());
            return "-1";
        }
    }
}
