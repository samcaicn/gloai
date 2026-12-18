package com.android.internal.telephony.satellite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Context;
import android.util.ArraySet;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.configupdate.ConfigProviderAdaptor;
import com.android.internal.telephony.satellite.nano.SatelliteConfigData;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteConfig {
    private SatelliteConfigData.SatelliteConfigProto mConfigData;
    private Boolean mIsSatelliteRegionAllowed;
    private List<String> mSatelliteRegionCountryCodes;
    private int mVersion;
    private Map<Integer, Map<String, Set<Integer>>> mSupportedServicesPerCarrier = getCarrierSupportedSatelliteServices();
    private File mSatS2File = null;

    public SatelliteConfig(SatelliteConfigData.SatelliteConfigProto satelliteConfigProto) {
        this.mConfigData = satelliteConfigProto;
        this.mVersion = satelliteConfigProto.version;
        this.mSatelliteRegionCountryCodes = List.of((Object[]) this.mConfigData.deviceSatelliteRegion.countryCodes);
        this.mIsSatelliteRegionAllowed = Boolean.valueOf(this.mConfigData.deviceSatelliteRegion.isAllowed);
        Log.d("SatelliteConfig", "mVersion:" + this.mVersion + " | mSupportedServicesPerCarrier:" + this.mSupportedServicesPerCarrier + " | mSatelliteRegionCountryCodes:" + String.join(",", this.mSatelliteRegionCountryCodes) + " | mIsSatelliteRegionAllowed:" + this.mIsSatelliteRegionAllowed + " |  | s2CellFile size:" + this.mConfigData.deviceSatelliteRegion.s2CellFile.length);
    }

    private Map<Integer, Map<String, Set<Integer>>> getCarrierSupportedSatelliteServices() {
        SatelliteConfigData.CarrierSupportedSatelliteServicesProto[] carrierSupportedSatelliteServicesProtoArr = this.mConfigData.carrierSupportedSatelliteServices;
        HashMap hashMap = new HashMap();
        for (SatelliteConfigData.CarrierSupportedSatelliteServicesProto carrierSupportedSatelliteServicesProto : carrierSupportedSatelliteServicesProtoArr) {
            SatelliteConfigData.SatelliteProviderCapabilityProto[] satelliteProviderCapabilityProtoArr = carrierSupportedSatelliteServicesProto.supportedSatelliteProviderCapabilities;
            HashMap hashMap2 = new HashMap();
            for (SatelliteConfigData.SatelliteProviderCapabilityProto satelliteProviderCapabilityProto : satelliteProviderCapabilityProtoArr) {
                String str = satelliteProviderCapabilityProto.carrierPlmn;
                HashSet hashSet = new HashSet();
                for (int i : satelliteProviderCapabilityProto.allowedServices) {
                    hashSet.add(Integer.valueOf(i));
                }
                hashMap2.put(str, hashSet);
            }
            hashMap.put(Integer.valueOf(carrierSupportedSatelliteServicesProto.carrierId), hashMap2);
        }
        return hashMap;
    }

    @NonNull
    public List<String> getAllSatellitePlmnsForCarrier(int i) {
        Map<String, Set<Integer>> map;
        Map<Integer, Map<String, Set<Integer>>> map2 = this.mSupportedServicesPerCarrier;
        if (map2 != null && (map = map2.get(Integer.valueOf(i))) != null) {
            return new ArrayList(map.keySet());
        }
        Log.d("SatelliteConfig", "getAllSatellitePlmnsForCarrier : mConfigData is null or no config data");
        return new ArrayList();
    }

    @NonNull
    public Map<String, Set<Integer>> getSupportedSatelliteServices(int i) {
        Map<Integer, Map<String, Set<Integer>>> map = this.mSupportedServicesPerCarrier;
        if (map != null) {
            Map<String, Set<Integer>> map2 = map.get(Integer.valueOf(i));
            if (map2 != null) {
                return map2;
            }
            Log.d("SatelliteConfig", "No supported services found for carrier=" + i);
        } else {
            Log.d("SatelliteConfig", "mSupportedServicesPerCarrier is null");
        }
        return new HashMap();
    }

    @NonNull
    public Set<Integer> getAllSatelliteCarrierIds() {
        if (this.mSupportedServicesPerCarrier != null) {
            return new ArraySet(this.mSupportedServicesPerCarrier.keySet());
        }
        return new ArraySet();
    }

    @NonNull
    public List<String> getDeviceSatelliteCountryCodes() {
        List<String> list = this.mSatelliteRegionCountryCodes;
        if (list != null) {
            return list;
        }
        Log.d("SatelliteConfig", "getDeviceSatelliteCountryCodes : mConfigData is null or no config data");
        return new ArrayList();
    }

    @Nullable
    public Boolean isSatelliteDataForAllowedRegion() {
        if (this.mIsSatelliteRegionAllowed == null) {
            Log.d("SatelliteConfig", "getIsSatelliteRegionAllowed : mConfigData is null or no config data");
        }
        return this.mIsSatelliteRegionAllowed;
    }

    @Nullable
    public File getSatelliteS2CellFile(@Nullable Context context) {
        SatelliteConfigData.SatelliteRegionProto satelliteRegionProto;
        if (context == null) {
            Log.d("SatelliteConfig", "getSatelliteS2CellFile : context is null");
            return null;
        }
        if (isFileExist(this.mSatS2File)) {
            Log.d("SatelliteConfig", "File mSatS2File is already exist");
            return this.mSatS2File;
        }
        SatelliteConfigData.SatelliteConfigProto satelliteConfigProto = this.mConfigData;
        if (satelliteConfigProto == null || (satelliteRegionProto = satelliteConfigProto.deviceSatelliteRegion) == null) {
            Log.d("SatelliteConfig", "getSatelliteS2CellFile: mConfigData is null or mConfigData.deviceSatelliteRegion is null");
            return null;
        }
        File copySatS2FileToPhoneDirectory = copySatS2FileToPhoneDirectory(context, satelliteRegionProto.s2CellFile);
        this.mSatS2File = copySatS2FileToPhoneDirectory;
        return copySatS2FileToPhoneDirectory;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    @Nullable
    public File copySatS2FileToPhoneDirectory(@Nullable Context context, @Nullable byte[] bArr) {
        if (context == null || bArr == null) {
            Log.d("SatelliteConfig", "copySatS2FileToPhoneDirectory : context or byteArrayFile are null");
            return null;
        }
        File dir = context.getDir(ConfigProviderAdaptor.DOMAIN_SATELLITE, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        Path resolve = dir.toPath().resolve("s2_cell_file");
        try {
            Files.copy(new ByteArrayInputStream(bArr), resolve, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            Log.e("SatelliteConfig", "copySatS2FileToPhoneDirectory: ex=" + e);
        }
        return resolve.toFile();
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public boolean isFileExist(@Nullable File file) {
        if (file == null) {
            Log.d("SatelliteConfig", "isFileExist : file is null");
            return false;
        }
        return file.exists();
    }
}
