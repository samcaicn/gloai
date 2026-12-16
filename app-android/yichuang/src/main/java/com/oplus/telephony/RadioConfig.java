package com.oplus.telephony;

import android.os.Message;
import com.oplus.telephony.EfsItems;
import com.oplus.telephony.NvItems;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioConfig {
    static final String LOG_TAG = "RadioConfig";
    private static RadioConfig sInstance = null;

    private RadioConfig() {
    }

    public static RadioConfig getInstance() {
        RadioConfig radioConfig;
        synchronized (RadioConfig.class) {
            if (sInstance == null) {
                sInstance = new RadioConfig();
            }
            radioConfig = sInstance;
        }
        return radioConfig;
    }

    public void getNr5gRrcPciLockInfo(Message msg) {
        RadioManager.getInstance().readEfsItem(0, msg);
    }

    public void setNr5gRrcPciLockInfo(EfsItems.Nr5gRrcPciLockInfo lockInfo, Message msg) {
        RadioManager.getInstance().writeEfsItem(0, lockInfo.toByteArray(), msg);
    }

    public void setNr5gRrcPciLockInfo(int subId, EfsItems.Nr5gRrcPciLockInfo info, Message msg) {
        RadioManager.createForSubscriptionId(subId).writeEfsItem(0, info.toByteArray(), msg);
    }

    public void getGrrCsfbFilterArfcn(Message msg) {
        RadioManager.getInstance().readEfsItem(1, msg);
    }

    public void setGrrCsfbFilterArfcn(EfsItems.GrrCsfbFilterArfcn info, Message msg) {
        RadioManager.getInstance().writeEfsItem(1, info.toByteArray(), msg);
    }

    public void getGeranGrrGeranFakeBsWeight(Message msg) {
        RadioManager.getInstance().readEfsItem(3, msg);
    }

    public void setGeranGrrGeranFakeBsWeight(EfsItems.GeranGrrGeranFakeBsWeight info, Message msg) {
        RadioManager.getInstance().writeEfsItem(3, info.toByteArray(), msg);
    }

    public void getLteBsrTimerConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(15, msg);
    }

    public void setLteBsrTimerConfig(EfsItems.LteBsrTimerConfig info, Message msg) {
        RadioManager.getInstance().writeEfsItem(15, info.toByteArray(), msg);
    }

    public void getLteBandPref_1_64(Message msg) {
        RadioManager.getInstance().readEfsItem(16, msg);
    }

    public void setLteBandPref_1_64(EfsItems.LteBandPref info, Message msg) {
        RadioManager.getInstance().writeEfsItem(16, info.toByteArray(), msg);
    }

    public void getLteBandPref_65_256(Message msg) {
        RadioManager.getInstance().readEfsItem(39, msg);
    }

    public void setLteBandPref_65_256(EfsItems.LteBandPref info, Message msg) {
        RadioManager.getInstance().writeEfsItem(39, info.toByteArray(), msg);
    }

    public void getLteRoamingSetting(Message msg) {
        RadioManager.getInstance().readEfsItem(17, msg);
    }

    public void setLteRoamingSetting(EfsItems.LteRoamingSettings info, Message msg) {
        RadioManager.getInstance().writeEfsItem(17, info.toByteArray(), msg);
    }

    public void getLte4x4MimoSetting(Message msg) {
        RadioManager.getInstance().readEfsItem(20, msg);
    }

    public void setLte4x4MimoSetting(EfsItems.Lte44MimoSetting info, Message msg) {
        RadioManager.getInstance().writeEfsItem(20, info.toByteArray(), msg);
    }

    public void getLtePciEarfcnLock(Message msg) {
        RadioManager.getInstance().readEfsItem(23, msg);
    }

    public void setLtePciEarfcnLock(EfsItems.CellRestrictOptParams info, Message msg) {
        RadioManager.getInstance().writeEfsItem(23, info.toByteArray(), msg);
    }

    public void getNasT3402(Message msg) {
        RadioManager.getInstance().readEfsItem(24, msg);
    }

    public void setNasT3402(EfsItems.NasT3402 info, Message msg) {
        RadioManager.getInstance().writeEfsItem(24, info.toByteArray(), msg);
    }

    public void getSlotCycle(Message msg) {
        RadioManager.getInstance().readNv(5, msg);
    }

    public void setSlotCycle(NvItems.Nv5 info, Message msg) {
        RadioManager.getInstance().writeNv(5, info.toByteArray(), msg);
    }

    public void getModTerm(Message msg) {
        RadioManager.getInstance().readNv(34, msg);
    }

    public void setModTerm(NvItems.Nv34 info, Message msg) {
        RadioManager.getInstance().writeNv(34, info.toByteArray(), msg);
    }

    public void getModTermForSid(Message msg) {
        RadioManager.getInstance().readNv(35, msg);
    }

    public void setModTermForSid(NvItems.Nv35 info, Message msg) {
        RadioManager.getInstance().writeNv(35, info.toByteArray(), msg);
    }

    public void getModTermForNid(Message msg) {
        RadioManager.getInstance().readNv(36, msg);
    }

    public void setModTermForNid(NvItems.Nv36 info, Message msg) {
        RadioManager.getInstance().writeNv(36, info.toByteArray(), msg);
    }

    public void getConKeyDtmf(Message msg) {
        RadioManager.getInstance().readNv(67, msg);
    }

    public void setConKeyDtmf(NvItems.Nv67 info, Message msg) {
        RadioManager.getInstance().writeNv(67, info.toByteArray(), msg);
    }

    public void getLockCode(Message msg) {
        RadioManager.getInstance().readNv(82, msg);
    }

    public void setLockCode(NvItems.Nv82 info, Message msg) {
        RadioManager.getInstance().writeNv(82, info.toByteArray(), msg);
    }

    public void getSecCode(Message msg) {
        RadioManager.getInstance().readNv(85, msg);
    }

    public void setSecCode(NvItems.Nv85 info, Message msg) {
        RadioManager.getInstance().writeNv(85, info.toByteArray(), msg);
    }

    public void getVoicePrivacy(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_VOICE_PRIV_I, msg);
    }

    public void setVoicePrivacy(NvItems.Nv179 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_VOICE_PRIV_I, info.toByteArray(), msg);
    }

    public void getOtksl(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_OTKSL_I, msg);
    }

    public void setOtksl(NvItems.Nv219 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_OTKSL_I, info.toByteArray(), msg);
    }

    public void getRadioConfigrationPref(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_PREF_FOR_RC_I, msg);
    }

    public void setRadioConfigrationPref(NvItems.Nv405 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_PREF_FOR_RC_I, info.toByteArray(), msg);
    }

    public void getBandPref(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_BAND_PREF_I, msg);
    }

    public void setBandPref(NvItems.Nv441 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_BAND_PREF_I, info.toByteArray(), msg);
    }

    public void getHdrRxDiversity(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_HDR_RX_DIVERSITY_CTRL_I, msg);
    }

    public void setHdrRxDiversity(NvItems.Nv818 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_HDR_RX_DIVERSITY_CTRL_I, info.toByteArray(), msg);
    }

    public void getCdmaRxDiversity(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_CDMA_RX_DIVERSITY_CTRL_I, msg);
    }

    public void setCdmaRxDiversity(NvItems.Nv1018 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_CDMA_RX_DIVERSITY_CTRL_I, info.toByteArray(), msg);
    }

    public void getDdtmSettings(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_DDTM_SETTINGS_I, msg);
    }

    public void setDdtmSettings(NvItems.Nv3634 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_DDTM_SETTINGS_I, info.toByteArray(), msg);
    }

    public void getCdmaSo68Enabled(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_CDMA_SO68_ENABLED_I, msg);
    }

    public void setCdmaSo68Enabled(NvItems.Nv4102 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_CDMA_SO68_ENABLED_I, info.toByteArray(), msg);
    }

    public void getHdrscpAtConfig(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_HDRSCP_FORCE_AT_CONFIG_I, msg);
    }

    public void setHdrscpAtConfig(NvItems.Nv4964 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_HDRSCP_FORCE_AT_CONFIG_I, info.toByteArray(), msg);
    }

    public void getCdmaSo73Enabled(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_CDMA_SO73_ENABLED_I, msg);
    }

    public void setCdmaSo73Enabled(NvItems.Nv7166 info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_CDMA_SO73_ENABLED_I, info.toByteArray(), msg);
    }

    public void getImeiSvn(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_UE_IMEISV_SVN_I, msg);
    }

    public void setImeiSvn(NvItems.ImeiSvn info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_UE_IMEISV_SVN_I, info.toByteArray(), msg);
    }

    public void getNvBackupState(Message msg) {
        RadioManager.getInstance().readEfsItem(25, msg);
    }

    public void setNvBackupEnableOrDisable(EfsItems.OemMcfgItem info, Message msg) {
        RadioManager.getInstance().writeEfsItem(25, info.toByteArray(), msg);
    }

    public void getHangupEnabledConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(26, msg);
    }

    public void setHangupEnabledConfig(EfsItems.HangupEnabled info, Message msg) {
        RadioManager.getInstance().writeEfsItem(26, info.toByteArray(), msg);
    }

    public void getPsActiveDurationConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(27, msg);
    }

    public void setPsActiveDurationConfig(EfsItems.PsActiveDuration info, Message msg) {
        RadioManager.getInstance().writeEfsItem(27, info.toByteArray(), msg);
    }

    public void getPsDormancyConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(28, msg);
    }

    public void setPsDormancyConfig(EfsItems.PsDormancy info, Message msg) {
        RadioManager.getInstance().writeEfsItem(28, info.toByteArray(), msg);
    }

    public void getMaxScanTimeConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(29, msg);
    }

    public void setMaxScanTimeConfig(EfsItems.MaxScanTime info, Message msg) {
        RadioManager.getInstance().writeEfsItem(29, info.toByteArray(), msg);
    }

    public void getCustomScanEnabledConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(30, msg);
    }

    public void setCustomScanEnabledConfig(EfsItems.CustomScanEnabled info, Message msg) {
        RadioManager.getInstance().writeEfsItem(30, info.toByteArray(), msg);
    }

    public void getLteHdrScanIntervalConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(31, msg);
    }

    public void setLteHdrScanIntervalConfig(EfsItems.LteHdrScanInterval info, Message msg) {
        RadioManager.getInstance().writeEfsItem(31, info.toByteArray(), msg);
    }

    public void getMobCaiRevConfig(Message msg) {
        RadioManager.getInstance().readNv(6, msg);
    }

    public void setMobCaiRevConfig(NvItems.Nv6 info, Message msg) {
        RadioManager.getInstance().writeNv(6, info.toByteArray(), msg);
    }

    public void setCdma1xAdvanceCapability(EfsItems.Cdma1xAdvanceCapability capability, Message msg) {
        RadioManager.getInstance().writeEfsItem(14, capability.toByteArray(), msg);
    }

    public void getCdma1xAdvanceCapability(Message msg) {
        RadioManager.getInstance().readEfsItem(14, msg);
    }

    public void resetLteAvailFile(Message msg) {
        RadioManager.getInstance().deleteEfsItem(37, msg);
    }

    public void resetLteNotAvailFile(Message msg) {
        RadioManager.getInstance().deleteEfsItem(38, msg);
    }

    public void deleteMcc2ArfcnFile(Message msg) {
        RadioManager.getInstance().deleteEfsItem(85, msg);
    }

    public void getDssSettings(Message msg) {
        RadioManager.getInstance().readEfsItem(11, msg);
    }

    public void setDssSetting(EfsItems.DSSBandInfo info, Message msg) {
        RadioManager.getInstance().writeEfsItem(11, info.toByteArray(), msg);
    }

    public void setPubkeyIndexToModem(EfsItems.PubkeyIndex info, Message msg) {
        RadioManager.getInstance().writeEfsItem(36, info.toByteArray(), msg);
    }

    public void getHdrSlottedModeConfigration(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_HDRIDLE_DESIRED_SLOTTED_MODE_CONFIG_I, msg);
    }

    public void getGpsoneSeedposOption(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_GPS1_SEEDPOS_OPTION_I, msg);
    }

    public void setGpsoneSeedposOption(NvItems.GpsoneSeedposOption info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_GPS1_SEEDPOS_OPTION_I, info.toByteArray(), msg);
    }

    public void getCgpsDpoControl(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_CGPS_DPO_CONTROL_I, msg);
    }

    public void setCgpsDpoControl(NvItems.CgpsDpoControl info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_CGPS_DPO_CONTROL_I, info.toByteArray(), msg);
    }

    public void getCgpsMinimumGpsWeekNumber(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_CGPS_MIN_GPS_WEEKNUM_I, msg);
    }

    public void setCgpsMinimumGpsWeekNumber(NvItems.CgpsMinimumGpsWeekNumber info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_CGPS_MIN_GPS_WEEKNUM_I, info.toByteArray(), msg);
    }

    public void getGpsCgpsMeGnssConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(52, msg);
    }

    public void setGpsCgpsMeGnssConfig(EfsItems.GpsCgpsMeGnssConfig info, Message msg) {
        RadioManager.getInstance().writeEfsItem(52, info.toByteArray(), msg);
    }

    public void getGpsCgpsPeGnssNvVehicleDrTimeout(Message msg) {
        RadioManager.getInstance().readEfsItem(53, msg);
    }

    public void setGpsCgpsPeGnssNvVehicleDrTimeout(EfsItems.GpsCgpsPeGnssNvVehicleDrTimeout info, Message msg) {
        RadioManager.getInstance().writeEfsItem(53, info.toByteArray(), msg);
    }

    public void getGpsCgpsSmGnssLmHepeThresholdDrFixes(Message msg) {
        RadioManager.getInstance().readEfsItem(54, msg);
    }

    public void setGpsCgpsSmGnssLmHepeThresholdDrFixes(EfsItems.GpsCgpsSmGnssLmHepeThresholdDrFixes info, Message msg) {
        RadioManager.getInstance().writeEfsItem(54, info.toByteArray(), msg);
    }

    public void getGpsCgpsMeGnssMeForcedMbEngagementConfig(Message msg) {
        RadioManager.getInstance().readEfsItem(55, msg);
    }

    public void setGpsCgpsMeGnssMeForcedMbEngagementConfig(EfsItems.GpsCgpsMeGnssMeForcedMbEngagementConfig info, Message msg) {
        RadioManager.getInstance().writeEfsItem(55, info.toByteArray(), msg);
    }

    public void getGpsCgpsMeGnssMultibandConfiguration(Message msg) {
        RadioManager.getInstance().readEfsItem(56, msg);
    }

    public void setGpsCgpsMeGnssMultibandConfiguration(EfsItems.GpsCgpsMeGnssMultibandConfiguration info, Message msg) {
        RadioManager.getInstance().writeEfsItem(56, info.toByteArray(), msg);
    }

    public void getGpsCgpsMeGnssPowerOptimizationControl(Message msg) {
        RadioManager.getInstance().readEfsItem(EfsItemIds.EFS_ID_GPS_CGPS_ME_GNSS_POWER_OPTIMIZATION_CONTROL, msg);
    }

    public void setGpsCgpsMeGnssPowerOptimizationControl(EfsItems.GpsCgpsMeGnssPowerOptimizationControl info, Message msg) {
        RadioManager.getInstance().writeEfsItem(EfsItemIds.EFS_ID_GPS_CGPS_ME_GNSS_POWER_OPTIMIZATION_CONTROL, info.toByteArray(), msg);
    }

    public void getPowerUpDelayValue(Message msg) {
        RadioManager.getInstance().readNv(NvItemIds.NV_UIM_CONFIG_PARAMETERS_I, msg);
    }

    public void setPowerUpDelayValue(NvItems.PowerUpDelayValue info, Message msg) {
        RadioManager.getInstance().writeNv(NvItemIds.NV_UIM_CONFIG_PARAMETERS_I, info.toByteArray(), msg);
    }

    public void getModePref(Message msg) {
        RadioManager.getInstance().readEfsItem(88, msg);
    }

    public void setDisableNvBackup(EfsItems.OemNvRestoreDisable info, Message msg) {
        RadioManager.getInstance().writeEfsItem(EfsItemIds.EFS_ID_OEM_NV_RESTORE_DISABLE, info.toByteArray(), msg);
    }

    public void deleteDisableNvBackup(Message msg) {
        RadioManager.getInstance().deleteEfsItem(EfsItemIds.EFS_ID_OEM_NV_RESTORE_DISABLE, msg);
    }

    public void getrfhwid(Message msg) {
        RadioManager.getInstance().readEfsItem(EfsItemIds.EFS_ID_RF_HWID, msg);
    }

    public void setrfhwid(EfsItems.RFHWID info, Message msg) {
        RadioManager.getInstance().writeEfsItem(EfsItemIds.EFS_ID_RF_HWID, info.mHwid, msg);
    }
}
