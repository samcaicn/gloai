package com.android.internal.telephony.d2d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.telecom.Log;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.d2d.TransportProtocol;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class Communicator implements TransportProtocol.Callback {
    public static final int AUDIO_CODEC_AMR_NB = 3;
    public static final int AUDIO_CODEC_AMR_WB = 2;
    public static final int AUDIO_CODEC_EVS = 1;
    public static final int BATTERY_STATE_CHARGING = 3;
    public static final int BATTERY_STATE_GOOD = 2;
    public static final int BATTERY_STATE_LOW = 1;
    public static final int COVERAGE_GOOD = 2;
    public static final int COVERAGE_POOR = 1;
    public static final int MESSAGE_CALL_AUDIO_CODEC = 2;
    public static final int MESSAGE_CALL_RADIO_ACCESS_TYPE = 1;
    public static final int MESSAGE_DEVICE_BATTERY_STATE = 3;
    public static final int MESSAGE_DEVICE_NETWORK_COVERAGE = 4;
    public static final int RADIO_ACCESS_TYPE_IWLAN = 2;
    public static final int RADIO_ACCESS_TYPE_LTE = 1;
    public static final int RADIO_ACCESS_TYPE_NR = 3;
    private TransportProtocol mActiveTransport;
    private Callback mCallback;
    private boolean mIsNegotiated;
    private boolean mIsNegotiationAttempted;
    private List<TransportProtocol> mTransportProtocols = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface Callback {
        void onD2DAvailabilitychanged(boolean z);

        void onMessagesReceived(@NonNull Set<Message> set);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class Message {
        private int mType;
        private int mValue;

        public Message(int i, int i2) {
            this.mType = i;
            this.mValue = i2;
        }

        public int getType() {
            return this.mType;
        }

        public int getValue() {
            return this.mValue;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Message message = (Message) obj;
            return this.mType == message.mType && this.mValue == message.mValue;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mType), Integer.valueOf(this.mValue));
        }

        public String toString() {
            return "Message{mType=" + Communicator.messageToString(this.mType) + ", mValue=" + Communicator.valueToString(this.mType, this.mValue) + '}';
        }
    }

    public Communicator(@NonNull List<TransportProtocol> list, @NonNull Callback callback) {
        Log.i(this, "Initializing communicator with transports: %s", new Object[]{list.stream().map(new Function() { // from class: com.android.internal.telephony.d2d.Communicator$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String lambda$new$0;
                lambda$new$0 = Communicator.lambda$new$0((TransportProtocol) obj);
                return lambda$new$0;
            }
        }).collect(Collectors.joining(","))});
        this.mTransportProtocols.addAll(list);
        this.mTransportProtocols.forEach(new Consumer() { // from class: com.android.internal.telephony.d2d.Communicator$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Communicator.this.lambda$new$1((TransportProtocol) obj);
            }
        });
        this.mCallback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$new$0(TransportProtocol transportProtocol) {
        return transportProtocol.getClass().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(TransportProtocol transportProtocol) {
        transportProtocol.setCallback(this);
    }

    @Nullable
    public TransportProtocol getActiveTransport() {
        return this.mActiveTransport;
    }

    public void onStateChanged(String str, int i) {
        Log.i(this, "onStateChanged: id=%s, newState=%d", new Object[]{str, Integer.valueOf(i)});
        if (i == 4 && this.mActiveTransport == null && !this.mIsNegotiationAttempted) {
            this.mIsNegotiated = false;
            this.mIsNegotiationAttempted = true;
            Log.i(this, "onStateChanged: call active; negotiate D2D.", new Object[0]);
            negotiateNextProtocol();
        }
    }

    @Override // com.android.internal.telephony.d2d.TransportProtocol.Callback
    public void onNegotiationSuccess(@NonNull TransportProtocol transportProtocol) {
        String simpleName;
        TransportProtocol transportProtocol2 = this.mActiveTransport;
        if (transportProtocol != transportProtocol2) {
            if (transportProtocol2 == null) {
                simpleName = "none";
            } else {
                simpleName = transportProtocol2.getClass().getSimpleName();
            }
            Log.w(this, "onNegotiationSuccess: ignored - %s negotiated but active transport is %s.", new Object[]{transportProtocol.getClass().getSimpleName(), simpleName});
        }
        Log.i(this, "onNegotiationSuccess: %s negotiated; setting active.", new Object[]{transportProtocol.getClass().getSimpleName()});
        this.mIsNegotiated = true;
        notifyD2DStatus(true);
    }

    @Override // com.android.internal.telephony.d2d.TransportProtocol.Callback
    public void onNegotiationFailed(@NonNull TransportProtocol transportProtocol) {
        Log.i(this, "onNegotiationFailed: %s failed to negotiate.", new Object[]{transportProtocol.getClass().getSimpleName()});
        this.mIsNegotiated = false;
        negotiateNextProtocol();
    }

    @Override // com.android.internal.telephony.d2d.TransportProtocol.Callback
    public void onMessagesReceived(@NonNull Set<Message> set) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onMessagesReceived(set);
        }
    }

    public void sendMessages(@NonNull Set<Message> set) {
        if (this.mActiveTransport == null || !this.mIsNegotiated) {
            Log.w(this, "sendMessages: no active transport", new Object[0]);
        } else {
            Log.i(this, "sendMessages: msgs=%d, activeTransport=%s", new Object[]{Integer.valueOf(set.size()), this.mActiveTransport.getClass().getSimpleName()});
            this.mActiveTransport.sendMessages(set);
        }
    }

    private void negotiateNextProtocol() {
        TransportProtocol nextCandidateProtocol = getNextCandidateProtocol();
        this.mActiveTransport = nextCandidateProtocol;
        if (nextCandidateProtocol == null) {
            Log.i(this, "negotiateNextProtocol: no remaining transports.", new Object[0]);
            notifyD2DStatus(false);
        } else {
            Log.i(this, "negotiateNextProtocol: trying %s", new Object[]{nextCandidateProtocol.getClass().getSimpleName()});
            this.mActiveTransport.startNegotiation();
        }
    }

    private TransportProtocol getNextCandidateProtocol() {
        int i = 0;
        if (this.mActiveTransport != null) {
            while (true) {
                if (i >= this.mTransportProtocols.size()) {
                    break;
                }
                if (this.mTransportProtocols.get(i) == this.mActiveTransport) {
                    int i2 = i + 1;
                    if (i2 < this.mTransportProtocols.size()) {
                        return this.mTransportProtocols.get(i2);
                    }
                } else {
                    i++;
                }
            }
        } else {
            if (this.mTransportProtocols.size() > 0) {
                return this.mTransportProtocols.get(0);
            }
            this.mIsNegotiated = false;
        }
        return null;
    }

    private void notifyD2DStatus(boolean z) {
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onD2DAvailabilitychanged(z);
        }
    }

    public static String messageToString(int i) {
        if (i == 1) {
            return "MESSAGE_CALL_RADIO_ACCESS_TYPE";
        }
        if (i == 2) {
            return "MESSAGE_CALL_AUDIO_CODEC";
        }
        if (i == 3) {
            return "MESSAGE_DEVICE_BATTERY_STATE";
        }
        if (i == 4) {
            return "MESSAGE_DEVICE_NETWORK_COVERAGE";
        }
        return PhoneConfigurationManager.SSSS;
    }

    public static String valueToString(int i, int i2) {
        if (i == 1) {
            if (i2 == 1) {
                return "RADIO_ACCESS_TYPE_LTE";
            }
            if (i2 == 2) {
                return "RADIO_ACCESS_TYPE_IWLAN";
            }
            if (i2 != 3) {
                return PhoneConfigurationManager.SSSS;
            }
            return "RADIO_ACCESS_TYPE_NR";
        }
        if (i == 2) {
            if (i2 == 1) {
                return "AUDIO_CODEC_EVS";
            }
            if (i2 == 2) {
                return "AUDIO_CODEC_AMR_WB";
            }
            if (i2 != 3) {
                return PhoneConfigurationManager.SSSS;
            }
            return "AUDIO_CODEC_AMR_NB";
        }
        if (i != 3) {
            if (i != 4) {
                return PhoneConfigurationManager.SSSS;
            }
            if (i2 == 1) {
                return "COVERAGE_POOR";
            }
            if (i2 != 2) {
                return PhoneConfigurationManager.SSSS;
            }
            return "COVERAGE_GOOD";
        }
        if (i2 == 1) {
            return "BATTERY_STATE_LOW";
        }
        if (i2 == 2) {
            return "BATTERY_STATE_GOOD";
        }
        if (i2 != 3) {
            return PhoneConfigurationManager.SSSS;
        }
        return "BATTERY_STATE_CHARGING";
    }

    public void setTransportActive(@NonNull final String str) {
        final Optional<TransportProtocol> findFirst = this.mTransportProtocols.stream().filter(new Predicate() { // from class: com.android.internal.telephony.d2d.Communicator$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$setTransportActive$2;
                lambda$setTransportActive$2 = Communicator.lambda$setTransportActive$2(str, (TransportProtocol) obj);
                return lambda$setTransportActive$2;
            }
        }).findFirst();
        if (!findFirst.isPresent()) {
            Log.w(this, "setTransportActive: %s is not a valid transport.", new Object[0]);
            return;
        }
        this.mTransportProtocols.stream().filter(new Predicate() { // from class: com.android.internal.telephony.d2d.Communicator$$ExternalSyntheticLambda3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$setTransportActive$3;
                lambda$setTransportActive$3 = Communicator.lambda$setTransportActive$3(findFirst, (TransportProtocol) obj);
                return lambda$setTransportActive$3;
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.d2d.Communicator$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((TransportProtocol) obj).forceNotNegotiated();
            }
        });
        findFirst.get().forceNegotiated();
        this.mActiveTransport = findFirst.get();
        this.mIsNegotiated = true;
        Log.i(this, "setTransportActive: %s has been forced active.", new Object[]{str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$setTransportActive$2(String str, TransportProtocol transportProtocol) {
        return transportProtocol.getClass().getSimpleName().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$setTransportActive$3(Optional optional, TransportProtocol transportProtocol) {
        return transportProtocol != optional.get();
    }

    @NonNull
    public List<TransportProtocol> getTransportProtocols() {
        return this.mTransportProtocols;
    }
}
