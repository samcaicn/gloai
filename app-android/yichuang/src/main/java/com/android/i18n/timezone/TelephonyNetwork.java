package com.android.i18n.timezone;

import android.icu.impl.PatternTokenizer;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class TelephonyNetwork {
    private final String countryIsoCode;
    private final MccMnc mccMnc;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class MccMnc {
        final String mcc;
        final String mnc;

        public MccMnc(String mcc, String mnc) {
            this.mcc = mcc;
            this.mnc = mnc;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            MccMnc mccMnc = (MccMnc) o;
            if (Objects.equals(this.mcc, mccMnc.mcc) && Objects.equals(this.mnc, mccMnc.mnc)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.mcc, this.mnc);
        }

        public String toString() {
            return "MccMnc{mcc=" + this.mcc + ", mnc=" + this.mnc + '}';
        }
    }

    public static TelephonyNetwork create(String mcc, String mnc, String countryIsoCode) {
        String normalizedCountryIso = XmlUtils.normalizeCountryIso(countryIsoCode);
        return new TelephonyNetwork(new MccMnc(mcc, mnc), normalizedCountryIso);
    }

    private TelephonyNetwork(MccMnc mccMnc, String countryIsoCode) {
        this.mccMnc = mccMnc;
        this.countryIsoCode = (String) Objects.requireNonNull(countryIsoCode);
    }

    public MccMnc getMccMnc() {
        return this.mccMnc;
    }

    public String getMcc() {
        return this.mccMnc.mcc;
    }

    public String getMnc() {
        return this.mccMnc.mnc;
    }

    public String getCountryIsoCode() {
        return this.countryIsoCode;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TelephonyNetwork that = (TelephonyNetwork) o;
        if (this.mccMnc.equals(that.mccMnc) && this.countryIsoCode.equals(that.countryIsoCode)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mccMnc, this.countryIsoCode);
    }

    public String toString() {
        return "TelephonyNetwork{mccMnc=" + this.mccMnc + ", countryIsoCode='" + this.countryIsoCode + PatternTokenizer.SINGLE_QUOTE + '}';
    }
}
