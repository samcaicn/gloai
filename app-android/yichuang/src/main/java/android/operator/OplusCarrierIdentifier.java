package android.operator;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCarrierIdentifier implements Parcelable {
    public static final Parcelable.Creator<OplusCarrierIdentifier> CREATOR = new Parcelable.Creator<OplusCarrierIdentifier>() { // from class: android.operator.OplusCarrierIdentifier.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusCarrierIdentifier createFromParcel(Parcel in) {
            return new OplusCarrierIdentifier(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusCarrierIdentifier[] newArray(int i) {
            return new OplusCarrierIdentifier[i];
        }
    };
    private String mGid1;
    private String mGid2;
    private String mIccid;
    private String mImsi;
    private String mMccmnc;
    private String mSpn;

    public OplusCarrierIdentifier(String mccmnc, String imsi, String iccid, String gid1, String gid2, String spn) {
        this.mMccmnc = mccmnc;
        this.mImsi = imsi;
        this.mIccid = iccid;
        this.mGid1 = gid1;
        this.mGid2 = gid2;
        this.mSpn = spn;
    }

    public OplusCarrierIdentifier(Parcel in) {
        this.mMccmnc = in.readString();
        this.mImsi = in.readString();
        this.mIccid = in.readString();
        this.mGid1 = in.readString();
        this.mGid2 = in.readString();
        this.mSpn = in.readString();
    }

    public String getMccmnc() {
        return this.mMccmnc;
    }

    public String getImsi() {
        return this.mImsi;
    }

    public String getIccid() {
        return this.mIccid;
    }

    public String getGid1() {
        return this.mGid1;
    }

    public String getGid2() {
        return this.mGid2;
    }

    public String getSpn() {
        return this.mSpn;
    }

    public String toString() {
        return "OplusCarrierIdentifier{" + this.mMccmnc + "," + this.mImsi + "," + this.mIccid + "," + this.mGid1 + "," + this.mGid2 + "," + this.mSpn + "}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OplusCarrierIdentifier that = (OplusCarrierIdentifier) obj;
        if (Objects.equals(this.mMccmnc, that.mMccmnc) && Objects.equals(this.mImsi, that.mImsi) && Objects.equals(this.mIccid, that.mIccid) && Objects.equals(this.mGid1, that.mGid1) && Objects.equals(this.mGid2, that.mGid2) && Objects.equals(this.mSpn, that.mSpn)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mMccmnc, this.mImsi, this.mIccid, this.mGid1, this.mGid2, this.mSpn);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mMccmnc);
        out.writeString(this.mImsi);
        out.writeString(this.mIccid);
        out.writeString(this.mGid1);
        out.writeString(this.mGid2);
        out.writeString(this.mSpn);
    }
}
