package com.yunke.earphonehub;
 class IEarphoneHub$Stub$Proxy implements com.yunke.earphonehub.IEarphoneHub {
    private android.os.IBinder mRemote;

    public IEarphoneHub$Stub$Proxy(android.os.IBinder p1)
    {
        this.mRemote = p1;
        return;
    }

    public void abandonButtonFocus(String p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            this.mRemote.transact(12, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public android.os.IBinder asBinder()
    {
        return this.mRemote;
    }

    public void closeAudioStream(String p4, int p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            v0.writeInt(p5);
            this.mRemote.transact(10, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public void closeSession(String p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            this.mRemote.transact(4, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public int getApiVersion()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            this.mRemote.transact(1, v0, v1, 0);
            v1.readException();
            Throwable v4_1 = v1.readInt();
            v1.recycle();
            v0.recycle();
            return v4_1;
        } catch (Throwable v4_2) {
            v1.recycle();
            v0.recycle();
            throw v4_2;
        }
    }

    public com.yunke.earphonehub.HubAvailability getAvailability(String p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            this.mRemote.transact(6, v0, v1, 0);
            v1.readException();
            Throwable v3_3 = ((com.yunke.earphonehub.HubAvailability) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, com.yunke.earphonehub.HubAvailability.CREATOR));
            v1.recycle();
            v0.recycle();
            return v3_3;
        } catch (Throwable v3_4) {
            v1.recycle();
            v0.recycle();
            throw v3_4;
        }
    }

    public android.os.Bundle getCapabilities()
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            this.mRemote.transact(2, v0, v1, 0);
            v1.readException();
            Throwable v4_3 = ((android.os.Bundle) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, android.os.Bundle.CREATOR));
            v1.recycle();
            v0.recycle();
            return v4_3;
        } catch (Throwable v4_4) {
            v1.recycle();
            v0.recycle();
            throw v4_4;
        }
    }

    public String getInterfaceDescriptor()
    {
        return "com.yunke.earphonehub.IEarphoneHub";
    }

    public com.yunke.earphonehub.EarphoneState getState(String p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            this.mRemote.transact(5, v0, v1, 0);
            v1.readException();
            Throwable v3_3 = ((com.yunke.earphonehub.EarphoneState) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, com.yunke.earphonehub.EarphoneState.CREATOR));
            v1.recycle();
            v0.recycle();
            return v3_3;
        } catch (Throwable v3_4) {
            v1.recycle();
            v0.recycle();
            throw v3_4;
        }
    }

    public com.yunke.earphonehub.StreamResult openAudioStream(String p4, com.yunke.earphonehub.StreamSpec p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            com.yunke.earphonehub.IEarphoneHub$_Parcel.b(v0, p5, 0);
            this.mRemote.transact(9, v0, v1, 0);
            v1.readException();
            Throwable v3_3 = ((com.yunke.earphonehub.StreamResult) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, com.yunke.earphonehub.StreamResult.CREATOR));
            v1.recycle();
            v0.recycle();
            return v3_3;
        } catch (Throwable v3_4) {
            v1.recycle();
            v0.recycle();
            throw v3_4;
        }
    }

    public com.yunke.earphonehub.SessionResult openSession(String p4, int p5, String[] p6, com.yunke.earphonehub.IEarphoneHubCallback p7)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            v0.writeInt(p5);
            v0.writeStringArray(p6);
            v0.writeStrongInterface(p7);
            this.mRemote.transact(3, v0, v1, 0);
            v1.readException();
            Throwable v3_4 = ((com.yunke.earphonehub.SessionResult) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, com.yunke.earphonehub.SessionResult.CREATOR));
            v1.recycle();
            v0.recycle();
            return v3_4;
        } catch (Throwable v3_5) {
            v1.recycle();
            v0.recycle();
            throw v3_5;
        }
    }

    public void releaseRecording(String p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            this.mRemote.transact(8, v0, v1, 0);
            v1.readException();
            v1.recycle();
            v0.recycle();
            return;
        } catch (Throwable v3_1) {
            v1.recycle();
            v0.recycle();
            throw v3_1;
        }
    }

    public com.yunke.earphonehub.RequestResult requestButtonFocus(String p4)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            this.mRemote.transact(11, v0, v1, 0);
            v1.readException();
            Throwable v3_3 = ((com.yunke.earphonehub.RequestResult) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, com.yunke.earphonehub.RequestResult.CREATOR));
            v1.recycle();
            v0.recycle();
            return v3_3;
        } catch (Throwable v3_4) {
            v1.recycle();
            v0.recycle();
            throw v3_4;
        }
    }

    public com.yunke.earphonehub.RequestResult requestRecording(String p4, com.yunke.earphonehub.RecordOptions p5)
    {
        android.os.Parcel v0 = android.os.Parcel.obtain();
        android.os.Parcel v1 = android.os.Parcel.obtain();
        try {
            v0.writeInterfaceToken("com.yunke.earphonehub.IEarphoneHub");
            v0.writeString(p4);
            com.yunke.earphonehub.IEarphoneHub$_Parcel.b(v0, p5, 0);
            this.mRemote.transact(7, v0, v1, 0);
            v1.readException();
            Throwable v3_3 = ((com.yunke.earphonehub.RequestResult) com.yunke.earphonehub.IEarphoneHub$_Parcel.a(v1, com.yunke.earphonehub.RequestResult.CREATOR));
            v1.recycle();
            v0.recycle();
            return v3_3;
        } catch (Throwable v3_4) {
            v1.recycle();
            v0.recycle();
            throw v3_4;
        }
    }
}
