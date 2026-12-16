package com.itgsa.opensdk.mediaunit;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.karaoke.framework.IKaraokeServiceAidlInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaUnitClientImpl implements MediaInterface {
    private static final String KARAOKE_SERVICE = "oplus.intent.action.FKARAOKE_SERVICE";
    private static final String PACKGE_NAME = "com.coloros.karaoke";
    private final String TAG = "MediaUnitClientImpl";
    private ServiceConnection mConnection = new ServiceConnection() { // from class: com.itgsa.opensdk.mediaunit.MediaUnitClientImpl.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            MediaUnitClientImpl.this.mKaraokeService = IKaraokeServiceAidlInterface.Stub.asInterface(service);
            Log.d("MediaUnitClientImpl", "onServiceConnected " + service + ", " + MediaUnitClientImpl.this.mKaraokeService);
            MediaUnitClientImpl.this.resetActiveClient(MediaUnitClientImpl.this.mPackageName, false);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName className) {
            Log.d("MediaUnitClientImpl", "onServiceDisconnected, " + MediaUnitClientImpl.this.mKaraokeService);
        }
    };
    private Context mContext;
    private IKaraokeServiceAidlInterface mKaraokeService;
    private String mPackageName;

    public MediaUnitClientImpl(Context context) {
        this.mContext = context;
        this.mPackageName = context.getPackageName();
    }

    private void bindKaraokeService() {
        if (this.mContext == null) {
            Log.w("MediaUnitClientImpl", "context is null");
        } else if (this.mKaraokeService == null) {
            Intent serviceIntent = new Intent(KARAOKE_SERVICE);
            serviceIntent.setPackage(PACKGE_NAME);
            boolean res = this.mContext.bindService(serviceIntent, this.mConnection, 1);
            Log.d("MediaUnitClientImpl", "bindService " + (res ? "succeeded" : "failed"));
        }
    }

    private void unbindKaraokeService() {
        if (this.mKaraokeService != null) {
            resetActiveClient("null", false);
            this.mContext.unbindService(this.mConnection);
            Log.d("MediaUnitClientImpl", "unbindService");
            this.mKaraokeService = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetActiveClient(String pkgName, boolean isShowDialog) {
        Log.d("MediaUnitClientImpl", "resetActiveClient pkgName=" + pkgName + " isShowDialog=" + isShowDialog);
        try {
            if (this.mKaraokeService != null) {
                this.mKaraokeService.resetActiveClient(pkgName, isShowDialog);
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "resetActiveClient() could not link to " + this.mKaraokeService + " binder death");
        }
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void openKTVDevice() {
        bindKaraokeService();
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void closeKTVDevice() {
        unbindKaraokeService();
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void setListenRecordSame(int param) {
        if (param != 1 && param != 0) {
            Log.w("MediaUnitClientImpl", "setListenRecordSame param invalid !");
            return;
        }
        boolean isWetSound = param != 0;
        try {
            if (this.mKaraokeService != null) {
                this.mKaraokeService.setRecordingWetSound(isWetSound);
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "setListenRecordSame() could not link to " + this.mKaraokeService + " binder death");
        }
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void setMixerSoundType(int param) {
        try {
            if (this.mKaraokeService != null) {
                this.mKaraokeService.setMixSoundType(param);
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "setMixSoundType() could not link to " + this.mKaraokeService + " binder death");
        }
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void setPlayFeedbackParam(int param) {
        try {
            if (this.mKaraokeService != null) {
                if (param == 1) {
                    this.mKaraokeService.setAudioLoopbackOn(true);
                } else if (param == 0) {
                    this.mKaraokeService.setAudioLoopbackOn(false);
                }
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "setAudioLoopbackOn() could not link to " + this.mKaraokeService + " binder death");
        }
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void setMicVolParam(int param) {
        try {
            if (this.mKaraokeService != null) {
                this.mKaraokeService.setVolume(param);
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "setVolume() could not link to " + this.mKaraokeService + " binder death");
        }
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void setToneMode(int toneValue) {
        try {
            if (this.mKaraokeService != null) {
                this.mKaraokeService.setTones(toneValue);
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "setTones() could not link to " + this.mKaraokeService + " binder death");
        }
    }

    @Override // com.itgsa.opensdk.mediaunit.MediaInterface
    public void setEqualizerType(int equalizerType) {
        try {
            if (this.mKaraokeService != null) {
                this.mKaraokeService.setEqualizerType(equalizerType);
            }
        } catch (RemoteException e) {
            Log.w("MediaUnitClientImpl", "setEqualizerType() could not link to " + this.mKaraokeService + " binder death");
        }
    }
}
