package com.yunke.earphonehub;
public abstract class IEarphoneHubCallback$Stub extends android.os.Binder implements com.yunke.earphonehub.IEarphoneHubCallback {
    static final int TRANSACTION_onAvailabilityChanged = 2;
    static final int TRANSACTION_onButtonEvent = 4;
    static final int TRANSACTION_onButtonFocusChanged = 5;
    static final int TRANSACTION_onRecordingChanged = 3;
    static final int TRANSACTION_onSessionRevoked = 6;
    static final int TRANSACTION_onStateChanged = 1;

    public IEarphoneHubCallback$Stub()
    {
        this.attachInterface(this, "com.yunke.earphonehub.IEarphoneHubCallback");
        return;
    }

    public static com.yunke.earphonehub.IEarphoneHubCallback asInterface(android.os.IBinder p2)
    {
        if (p2 != 0) {
            com.yunke.earphonehub.IEarphoneHubCallback v0_2 = p2.queryLocalInterface("com.yunke.earphonehub.IEarphoneHubCallback");
            if ((v0_2 == null) || (!(v0_2 instanceof com.yunke.earphonehub.IEarphoneHubCallback))) {
                return new com.yunke.earphonehub.IEarphoneHubCallback$Stub$Proxy(p2);
            } else {
                return ((com.yunke.earphonehub.IEarphoneHubCallback) v0_2);
            }
        } else {
            return 0;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this;
    }

    public boolean onTransact(int p4, android.os.Parcel p5, android.os.Parcel p6, int p7)
    {
        if ((p4 >= 1) && (p4 <= 16777215)) {
            p5.enforceInterface("com.yunke.earphonehub.IEarphoneHubCallback");
        }
        if (p4 != 1598968902) {
            switch (p4) {
                case 1:
                    this.onStateChanged(((com.yunke.earphonehub.EarphoneState) com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.a(p5, com.yunke.earphonehub.EarphoneState.CREATOR)));
                    break;
                case 2:
                    this.onAvailabilityChanged(((com.yunke.earphonehub.HubAvailability) com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.a(p5, com.yunke.earphonehub.HubAvailability.CREATOR)));
                    break;
                case 3:
                    this.onRecordingChanged(((com.yunke.earphonehub.RecordingInfo) com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.a(p5, com.yunke.earphonehub.RecordingInfo.CREATOR)));
                    break;
                case 4:
                    this.onButtonEvent(((com.yunke.earphonehub.ButtonEvent) com.yunke.earphonehub.IEarphoneHubCallback$_Parcel.a(p5, com.yunke.earphonehub.ButtonEvent.CREATOR)));
                    break;
                case 5:
                    int v4_3;
                    if (p5.readInt() == 0) {
                        v4_3 = 0;
                    } else {
                        v4_3 = 1;
                    }
                    this.onButtonFocusChanged(v4_3, p5.readInt());
                    break;
                case 6:
                    this.onSessionRevoked(p5.readInt());
                    break;
                default:
                    return super.onTransact(p4, p5, p6, p7);
            }
            return 1;
        } else {
            p6.writeString("com.yunke.earphonehub.IEarphoneHubCallback");
            return 1;
        }
    }
}
