package com.android.internal.telephony.satellite;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.util.Log;
import com.android.internal.telephony.configupdate.ConfigParser;
import com.android.internal.telephony.satellite.nano.SatelliteConfigData;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteConfigParser extends ConfigParser<SatelliteConfig> {
    public SatelliteConfigParser(@Nullable byte[] bArr) {
        super(bArr);
    }

    public SatelliteConfigParser(@NonNull InputStream inputStream) throws IOException {
        super(inputStream);
    }

    public SatelliteConfigParser(@NonNull File file) throws IOException {
        super(file);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, com.android.internal.telephony.satellite.SatelliteConfig] */
    @Override // com.android.internal.telephony.configupdate.ConfigParser
    protected void parseData(@Nullable byte[] bArr) {
        SatelliteConfigData.SatelliteConfigProto satelliteConfigProto;
        try {
            try {
                if (bArr == null) {
                    Log.d("SatelliteConfigParser", "config data is null");
                    return;
                }
                SatelliteConfigData.TelephonyConfigProto parseFrom = SatelliteConfigData.TelephonyConfigProto.parseFrom(bArr);
                if (parseFrom != null && (satelliteConfigProto = parseFrom.satellite) != null) {
                    this.mVersion = satelliteConfigProto.version;
                    this.mConfig = new SatelliteConfig(satelliteConfigProto);
                    Log.d("SatelliteConfigParser", "SatelliteConfig is created");
                    return;
                }
                Log.e("SatelliteConfigParser", "telephonyConfigData or telephonyConfigData.satellite is null");
            } catch (Exception e) {
                Log.e("SatelliteConfigParser", "Parse Error : " + e.getMessage());
                this.mVersion = -1;
                this.mConfig = null;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                this.mVersion = -1;
                this.mConfig = null;
            }
            throw th;
        }
    }
}
