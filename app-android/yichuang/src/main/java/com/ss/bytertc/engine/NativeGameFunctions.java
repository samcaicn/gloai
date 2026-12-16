package com.ss.bytertc.engine;

import android.content.Context;
import com.ss.bytertc.engine.handler.GameRTCEventHandler;
import org.webrtc.EglBase;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class NativeGameFunctions {
    public static native long nativeCreateEngine(Context context, String str, GameRTCEventHandler gameRTCEventHandler, String str2, EglBase.Context context2, long j);

    public static native void nativeDestroyEngine(long j);

    public static native void nativeDisableExternalAudioDevice(long j);

    public static native int nativeEnableAudioReceive(long j, String str, String str2, boolean z);

    public static native int nativeEnableAudioSend(long j, String str, boolean z);

    public static native void nativeEnableExternalAudioDevice(long j, int i, int i2, int i3, int i4);

    public static native int nativeEnableMicrophone(long j, String str, boolean z);

    public static native int nativeEnableSpeakerphone(long j, String str, boolean z);

    public static native String nativeGetSDKVersion();

    public static native int nativeJoinRoom(long j, String str, String str2, String str3, boolean z, boolean z2, int i, int i2);

    public static native int nativeLeaveRoom(long j, String str);

    public static native boolean nativePullExternalAudioFrame(long j, byte[] bArr, int i);

    public static native boolean nativePushExternalAudioFrame(long j, byte[] bArr, int i);

    public static native void nativeSetAppState(long j, String str);

    public static native void nativeSetAudioProfile(long j, int i);

    public static native void nativeSetAudioScenario(long j, int i);

    public static native void nativeSetNetworkType(long j, int i);

    public static native int nativeSetPlaybackVolume(long j, int i);

    public static native int nativeSetRecordingVolume(long j, int i);

    public static native int nativeSetRemoteAudioPlaybackVolume(long j, String str, String str2, int i);

    public static native int nativeUpdateOrientation(long j, String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10);

    public static native int nativeUpdatePosition(long j, String str, int i, int i2, int i3);

    public static native int nativeUpdateReceiveRange(long j, String str, int i, int i2);

    public static native int nativeUpdateToken(long j, String str, String str2);
}
