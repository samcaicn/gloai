package com.android.internal.telephony.uicc.euicc.apdu;

import androidx.annotation.Nullable;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.telephony.IccOpenLogicalChannelResponse;
import android.util.Base64;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.uicc.IccIoResult;
import com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback;
import com.android.internal.telephony.uicc.euicc.async.AsyncResultHelper;
import com.android.internal.telephony.util.DnsPacket;
import com.android.telephony.Rlog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ApduSender {
    private final String mAid;
    private final String mChannelKey;
    private final Object mChannelLock = new Object();
    private boolean mChannelOpened;
    private final String mChannelResponseKey;
    private final CloseLogicalChannelInvocation mCloseChannel;
    private final Context mContext;
    private final OpenLogicalChannelInvocation mOpenChannel;
    private final boolean mSupportExtendedApdu;
    private final TransmitApduLogicalChannelInvocation mTransmitApdu;

    /* JADX INFO: Access modifiers changed from: private */
    public static void logv(String str) {
        Rlog.v("ApduSender", str);
    }

    private static void logd(String str) {
        Rlog.d("ApduSender", str);
    }

    public ApduSender(Context context, int i, CommandsInterface commandsInterface, String str, boolean z) {
        this.mAid = str;
        this.mContext = context;
        this.mSupportExtendedApdu = z;
        this.mOpenChannel = new OpenLogicalChannelInvocation(commandsInterface);
        this.mCloseChannel = new CloseLogicalChannelInvocation(commandsInterface);
        this.mTransmitApdu = new TransmitApduLogicalChannelInvocation(commandsInterface);
        this.mChannelKey = "esim-channel_" + i;
        this.mChannelResponseKey = "esim-res-id_" + i;
        closeExistingChannelIfExists();
    }

    public void send(final RequestProvider requestProvider, final ApduSenderResultCallback apduSenderResultCallback, final Handler handler) {
        synchronized (this.mChannelLock) {
            if (this.mChannelOpened) {
                if (!Looper.getMainLooper().equals(Looper.myLooper())) {
                    logd("Logical channel has already been opened. Wait.");
                    try {
                        this.mChannelLock.wait(2000L);
                    } catch (InterruptedException unused) {
                    }
                    if (this.mChannelOpened) {
                        AsyncResultHelper.throwException(new ApduException("The logical channel is still in use."), apduSenderResultCallback, handler);
                        return;
                    }
                } else {
                    AsyncResultHelper.throwException(new ApduException("The logical channel is in use."), apduSenderResultCallback, handler);
                    return;
                }
            }
            this.mChannelOpened = true;
            this.mOpenChannel.invoke(this.mAid, new AsyncResultCallback<IccOpenLogicalChannelResponse>() { // from class: com.android.internal.telephony.uicc.euicc.apdu.ApduSender.1
                @Override // com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback
                public void onResult(IccOpenLogicalChannelResponse iccOpenLogicalChannelResponse) {
                    int i;
                    int channel = iccOpenLogicalChannelResponse.getChannel();
                    int status = iccOpenLogicalChannelResponse.getStatus();
                    byte[] selectResponse = iccOpenLogicalChannelResponse.getSelectResponse();
                    if (ApduSender.this.mAid.equals("A0000005591010FFFFFFFF8900000100") && status == 3 && (channel = PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).getInt(ApduSender.this.mChannelKey, -1)) != -1) {
                        ApduSender.logv("Try to use already opened channel: " + channel);
                        selectResponse = Base64.decode(PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).getString(ApduSender.this.mChannelResponseKey, PhoneConfigurationManager.SSSS), 0);
                        i = channel;
                        status = 1;
                    } else {
                        i = channel;
                    }
                    if (i == -1 || status != 1) {
                        synchronized (ApduSender.this.mChannelLock) {
                            ApduSender.this.mChannelOpened = false;
                            ApduSender.this.mChannelLock.notify();
                        }
                        apduSenderResultCallback.onException(new ApduException("Failed to open logical channel opened for AID: " + ApduSender.this.mAid + ", with status: " + status));
                        return;
                    }
                    RequestBuilder requestBuilder = new RequestBuilder(i, ApduSender.this.mSupportExtendedApdu);
                    if (ApduSender.this.mAid.equals("A0000005591010FFFFFFFF8900000100")) {
                        PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).edit().putInt(ApduSender.this.mChannelKey, i).apply();
                        PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).edit().putString(ApduSender.this.mChannelResponseKey, Base64.encodeToString(selectResponse, 0)).apply();
                    }
                    try {
                        requestProvider.buildRequest(selectResponse, requestBuilder);
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    Throwable th2 = th;
                    if (requestBuilder.getCommands().isEmpty() || th2 != null) {
                        ApduSender.this.closeAndReturn(i, null, th2, apduSenderResultCallback, handler);
                    } else {
                        ApduSender.this.sendCommand(requestBuilder.getCommands(), 0, apduSenderResultCallback, handler);
                    }
                }
            }, handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendCommand(final List<ApduCommand> list, final int i, final ApduSenderResultCallback apduSenderResultCallback, final Handler handler) {
        final ApduCommand apduCommand = list.get(i);
        this.mTransmitApdu.invoke(apduCommand, new AsyncResultCallback<IccIoResult>() { // from class: com.android.internal.telephony.uicc.euicc.apdu.ApduSender.2
            @Override // com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback
            public void onResult(IccIoResult iccIoResult) {
                ApduSender.this.getCompleteResponse(apduCommand.channel, iccIoResult, null, new AsyncResultCallback<IccIoResult>() { // from class: com.android.internal.telephony.uicc.euicc.apdu.ApduSender.2.1
                    @Override // com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback
                    public void onResult(IccIoResult iccIoResult2) {
                        ApduSender.logv("Full APDU response: " + iccIoResult2);
                        int i2 = iccIoResult2.sw1;
                        int i3 = (i2 << 8) | iccIoResult2.sw2;
                        if (i3 != 36864 && i2 != 145) {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            ApduSender apduSender = ApduSender.this;
                            int i4 = apduCommand.channel;
                            ApduException apduException = new ApduException(i3);
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            apduSender.closeAndReturn(i4, null, apduException, apduSenderResultCallback, handler);
                            return;
                        }
                        if (i < list.size() - 1 && apduSenderResultCallback.shouldContinueOnIntermediateResult(iccIoResult2)) {
                            AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                            ApduSender.this.sendCommand(list, i + 1, apduSenderResultCallback, handler);
                        } else {
                            AnonymousClass2 anonymousClass24 = AnonymousClass2.this;
                            ApduSender.this.closeAndReturn(apduCommand.channel, iccIoResult2.payload, null, apduSenderResultCallback, handler);
                        }
                    }
                }, handler);
            }
        }, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getCompleteResponse(final int i, IccIoResult iccIoResult, @Nullable ByteArrayOutputStream byteArrayOutputStream, final AsyncResultCallback<IccIoResult> asyncResultCallback, final Handler handler) {
        final ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream == null ? new ByteArrayOutputStream() : byteArrayOutputStream;
        byte[] bArr = iccIoResult.payload;
        if (bArr != null) {
            try {
                byteArrayOutputStream2.write(bArr);
            } catch (IOException unused) {
            }
        }
        if (iccIoResult.sw1 != 97) {
            iccIoResult.payload = byteArrayOutputStream2.toByteArray();
            asyncResultCallback.onResult(iccIoResult);
        } else {
            this.mTransmitApdu.invoke(new ApduCommand(i, 0, DnsPacket.DnsRecord.NAME_COMPRESSION, 0, 0, iccIoResult.sw2, PhoneConfigurationManager.SSSS), new AsyncResultCallback<IccIoResult>() { // from class: com.android.internal.telephony.uicc.euicc.apdu.ApduSender.3
                @Override // com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback
                public void onResult(IccIoResult iccIoResult2) {
                    ApduSender.this.getCompleteResponse(i, iccIoResult2, byteArrayOutputStream2, asyncResultCallback, handler);
                }
            }, handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeAndReturn(int i, @Nullable final byte[] bArr, @Nullable final Throwable th, final ApduSenderResultCallback apduSenderResultCallback, Handler handler) {
        this.mCloseChannel.invoke(Integer.valueOf(i), new AsyncResultCallback<Boolean>() { // from class: com.android.internal.telephony.uicc.euicc.apdu.ApduSender.4
            @Override // com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback
            public void onResult(Boolean bool) {
                synchronized (ApduSender.this.mChannelLock) {
                    try {
                        if (ApduSender.this.mAid.equals("A0000005591010FFFFFFFF8900000100")) {
                            PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).edit().remove(ApduSender.this.mChannelKey).apply();
                            PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).edit().remove(ApduSender.this.mChannelResponseKey).apply();
                        }
                        ApduSender.this.mChannelOpened = false;
                        ApduSender.this.mChannelLock.notify();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Throwable th3 = th;
                if (th3 == null) {
                    apduSenderResultCallback.onResult(bArr);
                } else {
                    apduSenderResultCallback.onException(th3);
                }
            }
        }, handler);
    }

    private void closeExistingChannelIfExists() {
        final int i;
        if (this.mCloseChannel == null || (i = PreferenceManager.getDefaultSharedPreferences(this.mContext).getInt(this.mChannelKey, -1)) == -1) {
            return;
        }
        logv("Trying to clean up the opened channel : " + i);
        synchronized (this.mChannelLock) {
            this.mChannelOpened = true;
            this.mChannelLock.notify();
        }
        this.mCloseChannel.invoke(Integer.valueOf(i), new AsyncResultCallback<Boolean>() { // from class: com.android.internal.telephony.uicc.euicc.apdu.ApduSender.5
            @Override // com.android.internal.telephony.uicc.euicc.async.AsyncResultCallback
            public void onResult(Boolean bool) {
                if (bool.booleanValue()) {
                    ApduSender.logv("Channel closed successfully: " + i);
                    PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).edit().remove(ApduSender.this.mChannelResponseKey).apply();
                    PreferenceManager.getDefaultSharedPreferences(ApduSender.this.mContext).edit().remove(ApduSender.this.mChannelKey).apply();
                }
                synchronized (ApduSender.this.mChannelLock) {
                    ApduSender.this.mChannelOpened = false;
                    ApduSender.this.mChannelLock.notify();
                }
            }
        }, new Handler());
    }
}
