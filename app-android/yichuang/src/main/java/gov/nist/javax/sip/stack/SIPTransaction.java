package gov.nist.javax.sip.stack;

import gov.nist.core.InternalErrorHandler;
import gov.nist.javax.sip.SIPConstants;
import gov.nist.javax.sip.SipProviderImpl;
import gov.nist.javax.sip.TransactionExt;
import gov.nist.javax.sip.header.CallID;
import gov.nist.javax.sip.header.Event;
import gov.nist.javax.sip.header.From;
import gov.nist.javax.sip.header.To;
import gov.nist.javax.sip.header.Via;
import gov.nist.javax.sip.header.ViaList;
import gov.nist.javax.sip.message.SIPMessage;
import gov.nist.javax.sip.message.SIPRequest;
import gov.nist.javax.sip.message.SIPResponse;
import java.io.IOException;
import java.net.InetAddress;
import java.security.cert.Certificate;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.sip.Dialog;
import javax.sip.IOExceptionEvent;
import javax.sip.ServerTransaction;
import javax.sip.Transaction;
import javax.sip.TransactionState;
import javax.sip.message.Request;
import javax.sip.message.Response;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class SIPTransaction extends MessageChannel implements Transaction, TransactionExt {
    protected static final int MAXIMUM_RETRANSMISSION_TICK_COUNT = 8;
    protected static final int T1 = 1;
    protected static final int TIMER_A = 1;
    protected static final int TIMER_B = 64;
    protected static final int TIMER_F = 64;
    protected static final int TIMER_H = 64;
    protected static final int TIMER_J = 64;
    protected transient Object applicationData;
    private String branch;
    private long cSeq;
    protected CallID callId;
    protected int collectionTime;
    private TransactionState currentState;
    private transient MessageChannel encapsulatedChannel;
    protected Event event;
    private transient Set<SIPTransactionEventListener> eventListeners;
    protected From from;
    protected String fromTag;
    protected boolean isMapped;
    protected boolean isSemaphoreAquired;
    protected SIPResponse lastResponse;
    private String method;
    protected SIPRequest originalRequest;
    protected String peerAddress;
    protected InetAddress peerInetAddress;
    protected InetAddress peerPacketSourceAddress;
    protected int peerPacketSourcePort;
    protected int peerPort;
    protected String peerProtocol;
    private transient int retransmissionTimerLastTickCount;
    private transient int retransmissionTimerTicksLeft;
    protected transient SIPTransactionStack sipStack;
    private boolean terminatedEventDelivered;
    protected int timeoutTimerTicksLeft;
    protected To to;
    protected boolean toListener;
    protected String toTag;
    protected String transactionId;
    public static final TransactionState INITIAL_STATE = null;
    public static final TransactionState TRYING_STATE = TransactionState.TRYING;
    public static final TransactionState CALLING_STATE = TransactionState.CALLING;
    public static final TransactionState PROCEEDING_STATE = TransactionState.PROCEEDING;
    public static final TransactionState COMPLETED_STATE = TransactionState.COMPLETED;
    public static final TransactionState CONFIRMED_STATE = TransactionState.CONFIRMED;
    public static final TransactionState TERMINATED_STATE = TransactionState.TERMINATED;
    protected int BASE_TIMER_INTERVAL = 500;
    protected int T4 = 5000 / this.BASE_TIMER_INTERVAL;
    protected int T2 = 4000 / this.BASE_TIMER_INTERVAL;
    protected int TIMER_I = this.T4;
    protected int TIMER_K = this.T4;
    protected int TIMER_D = 32000 / this.BASE_TIMER_INTERVAL;
    public long auditTag = 0;
    protected AtomicBoolean transactionTimerStarted = new AtomicBoolean(false);
    private Semaphore semaphore = new Semaphore(1, true);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
    class LingerTimer extends SIPStackTimerTask {
        public LingerTimer() {
            if (SIPTransaction.this.sipStack.isLoggingEnabled()) {
                SIPTransaction.this.sipStack.getStackLogger().logDebug("LingerTimer : " + SIPTransaction.this.getTransactionId());
            }
        }

        @Override // gov.nist.javax.sip.stack.SIPStackTimerTask
        protected void runTask() {
            SIPTransaction sIPTransaction = SIPTransaction.this;
            SIPTransactionStack sIPStack = sIPTransaction.getSIPStack();
            if (sIPStack.isLoggingEnabled()) {
                sIPStack.getStackLogger().logDebug("LingerTimer: run() : " + SIPTransaction.this.getTransactionId());
            }
            if (sIPTransaction instanceof SIPClientTransaction) {
                sIPStack.removeTransaction(sIPTransaction);
                sIPTransaction.close();
                return;
            }
            if (sIPTransaction instanceof ServerTransaction) {
                if (sIPStack.isLoggingEnabled()) {
                    sIPStack.getStackLogger().logDebug("removing" + ((Object) sIPTransaction));
                }
                sIPStack.removeTransaction(sIPTransaction);
                if (!sIPStack.cacheServerConnections) {
                    MessageChannel messageChannel = sIPTransaction.encapsulatedChannel;
                    int i2 = messageChannel.useCount - 1;
                    messageChannel.useCount = i2;
                    if (i2 <= 0) {
                        sIPTransaction.close();
                        return;
                    }
                }
                if (sIPStack.isLoggingEnabled() && !sIPStack.cacheServerConnections && sIPTransaction.isReliable()) {
                    sIPStack.getStackLogger().logDebug("Use Count = " + sIPTransaction.encapsulatedChannel.useCount);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SIPTransaction(SIPTransactionStack sIPTransactionStack, MessageChannel messageChannel) {
        this.sipStack = sIPTransactionStack;
        this.encapsulatedChannel = messageChannel;
        this.peerPort = messageChannel.getPeerPort();
        this.peerAddress = messageChannel.getPeerAddress();
        this.peerInetAddress = messageChannel.getPeerInetAddress();
        this.peerPacketSourcePort = messageChannel.getPeerPacketSourcePort();
        this.peerPacketSourceAddress = messageChannel.getPeerPacketSourceAddress();
        this.peerProtocol = messageChannel.getPeerProtocol();
        if (isReliable()) {
            this.encapsulatedChannel.useCount++;
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("use count for encapsulated channel" + ((Object) this) + " " + this.encapsulatedChannel.useCount);
            }
        }
        this.currentState = null;
        disableRetransmissionTimer();
        disableTimeoutTimer();
        this.eventListeners = Collections.synchronizedSet(new HashSet());
        addEventListener(sIPTransactionStack);
    }

    public boolean acquireSem() {
        boolean z = false;
        try {
            try {
                if (this.sipStack.getStackLogger().isLoggingEnabled()) {
                    this.sipStack.getStackLogger().logDebug("acquireSem [[[[" + ((Object) this));
                    this.sipStack.getStackLogger().logStackTrace();
                }
                z = this.semaphore.tryAcquire(1000L, TimeUnit.MILLISECONDS);
                if (this.sipStack.isLoggingEnabled()) {
                    this.sipStack.getStackLogger().logDebug("acquireSem() returning : " + z);
                }
                return z;
            } catch (Exception e2) {
                this.sipStack.getStackLogger().logError("Unexpected exception acquiring sem", e2);
                InternalErrorHandler.handleException(e2);
                this.isSemaphoreAquired = z;
                return false;
            }
        } finally {
            this.isSemaphoreAquired = z;
        }
    }

    public void addEventListener(SIPTransactionEventListener sIPTransactionEventListener) {
        this.eventListeners.add(sIPTransactionEventListener);
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public void close() {
        this.encapsulatedChannel.close();
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("Closing " + ((Object) this.encapsulatedChannel));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void disableRetransmissionTimer() {
        this.retransmissionTimerTicksLeft = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void disableTimeoutTimer() {
        this.timeoutTimerTicksLeft = -1;
    }

    public boolean doesCancelMatchTransaction(SIPRequest sIPRequest) {
        boolean z = false;
        if (getOriginalRequest() == null || getOriginalRequest().getMethod().equals(Request.CANCEL)) {
            return false;
        }
        ViaList viaHeaders = sIPRequest.getViaHeaders();
        if (viaHeaders != null) {
            Via first = viaHeaders.getFirst();
            String branch = first.getBranch();
            if (branch != null && !branch.toLowerCase().startsWith(SIPConstants.BRANCH_MAGIC_COOKIE_LOWER_CASE)) {
                branch = null;
            }
            if (branch == null || getBranch() == null) {
                if (this.sipStack.isLoggingEnabled()) {
                    this.sipStack.getStackLogger().logDebug("testing against " + ((Object) getOriginalRequest()));
                }
                if (getOriginalRequest().getRequestURI().equals(sIPRequest.getRequestURI()) && getOriginalRequest().getTo().equals(sIPRequest.getTo()) && getOriginalRequest().getFrom().equals(sIPRequest.getFrom()) && getOriginalRequest().getCallId().getCallId().equals(sIPRequest.getCallId().getCallId()) && getOriginalRequest().getCSeq().getSeqNumber() == sIPRequest.getCSeq().getSeqNumber() && first.equals(getOriginalRequest().getViaHeaders().getFirst())) {
                    z = true;
                }
            } else if (getBranch().equalsIgnoreCase(branch) && first.getSentBy().equals(getOriginalRequest().getViaHeaders().getFirst().getSentBy())) {
                z = true;
                if (this.sipStack.isLoggingEnabled()) {
                    this.sipStack.getStackLogger().logDebug("returning  true");
                }
            }
        }
        if (z) {
            setPassToListener();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void enableRetransmissionTimer() {
        enableRetransmissionTimer(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void enableRetransmissionTimer(int i2) {
        if (isInviteTransaction() && (this instanceof SIPClientTransaction)) {
            this.retransmissionTimerTicksLeft = i2;
        } else {
            this.retransmissionTimerTicksLeft = Math.min(i2, 8);
        }
        this.retransmissionTimerLastTickCount = this.retransmissionTimerTicksLeft;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void enableTimeoutTimer(int i2) {
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("enableTimeoutTimer " + ((Object) this) + " tickCount " + i2 + " currentTickCount = " + this.timeoutTimerTicksLeft);
        }
        this.timeoutTimerTicksLeft = i2;
    }

    protected abstract void fireRetransmissionTimer();

    protected abstract void fireTimeoutTimer();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void fireTimer() {
        if (this.timeoutTimerTicksLeft != -1) {
            int i2 = this.timeoutTimerTicksLeft - 1;
            this.timeoutTimerTicksLeft = i2;
            if (i2 == 0) {
                fireTimeoutTimer();
            }
        }
        if (this.retransmissionTimerTicksLeft != -1) {
            int i3 = this.retransmissionTimerTicksLeft - 1;
            this.retransmissionTimerTicksLeft = i3;
            if (i3 == 0) {
                enableRetransmissionTimer(this.retransmissionTimerLastTickCount * 2);
                fireRetransmissionTimer();
            }
        }
    }

    @Override // javax.sip.Transaction
    public Object getApplicationData() {
        return this.applicationData;
    }

    public final String getBranch() {
        if (this.branch == null) {
            this.branch = getOriginalRequest().getTopmostVia().getBranch();
        }
        return this.branch;
    }

    @Override // javax.sip.Transaction
    public String getBranchId() {
        return this.branch;
    }

    public final long getCSeq() {
        return this.cSeq;
    }

    @Override // gov.nist.javax.sip.TransactionExt
    public String getCipherSuite() throws UnsupportedOperationException {
        if (!(getMessageChannel() instanceof TLSMessageChannel)) {
            throw new UnsupportedOperationException("Not a TLS channel");
        }
        if (((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener() == null || ((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener().getHandshakeCompletedEvent() == null) {
            return null;
        }
        return ((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener().getHandshakeCompletedEvent().getCipherSuite();
    }

    public abstract Dialog getDialog();

    @Override // gov.nist.javax.sip.stack.MessageChannel, javax.sip.Transaction
    public String getHost() {
        return this.encapsulatedChannel.getHost();
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public String getKey() {
        return this.encapsulatedChannel.getKey();
    }

    public SIPResponse getLastResponse() {
        return this.lastResponse;
    }

    @Override // gov.nist.javax.sip.TransactionExt
    public Certificate[] getLocalCertificates() throws UnsupportedOperationException {
        if (!(getMessageChannel() instanceof TLSMessageChannel)) {
            throw new UnsupportedOperationException("Not a TLS channel");
        }
        if (((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener() == null || ((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener().getHandshakeCompletedEvent() == null) {
            return null;
        }
        return ((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener().getHandshakeCompletedEvent().getLocalCertificates();
    }

    public MessageChannel getMessageChannel() {
        return this.encapsulatedChannel;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public MessageProcessor getMessageProcessor() {
        return this.encapsulatedChannel.getMessageProcessor();
    }

    public final String getMethod() {
        return this.method;
    }

    public SIPRequest getOriginalRequest() {
        return this.originalRequest;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel, javax.sip.Transaction
    public String getPeerAddress() {
        return this.peerAddress;
    }

    @Override // gov.nist.javax.sip.TransactionExt
    public Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
        if (!(getMessageChannel() instanceof TLSMessageChannel)) {
            throw new UnsupportedOperationException("Not a TLS channel");
        }
        if (((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener() == null || ((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener().getHandshakeCompletedEvent() == null) {
            return null;
        }
        return ((TLSMessageChannel) getMessageChannel()).getHandshakeCompletedListener().getHandshakeCompletedEvent().getPeerCertificates();
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    protected InetAddress getPeerInetAddress() {
        return this.peerInetAddress;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public InetAddress getPeerPacketSourceAddress() {
        return this.peerPacketSourceAddress;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public int getPeerPacketSourcePort() {
        return this.peerPacketSourcePort;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel, javax.sip.Transaction
    public int getPeerPort() {
        return this.peerPort;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gov.nist.javax.sip.stack.MessageChannel
    public String getPeerProtocol() {
        return this.peerProtocol;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel, javax.sip.Transaction
    public int getPort() {
        return this.encapsulatedChannel.getPort();
    }

    @Override // javax.sip.Transaction
    public Request getRequest() {
        return this.originalRequest;
    }

    public Response getResponse() {
        return this.lastResponse;
    }

    @Override // javax.sip.Transaction
    public int getRetransmitTimer() {
        return 500;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public SIPTransactionStack getSIPStack() {
        return this.sipStack;
    }

    @Override // javax.sip.Transaction
    public SipProviderImpl getSipProvider() {
        return getMessageProcessor().getListeningPoint().getProvider();
    }

    public TransactionState getState() {
        return this.currentState;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel, javax.sip.Transaction
    public String getTransport() {
        return this.encapsulatedChannel.getTransport();
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public Via getViaHeader() {
        Via viaHeader = super.getViaHeader();
        try {
            viaHeader.setBranch(this.branch);
        } catch (ParseException e2) {
        }
        return viaHeader;
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public String getViaHost() {
        return getViaHeader().getHost();
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public int getViaPort() {
        return getViaHeader().getPort();
    }

    public int hashCode() {
        if (this.transactionId == null) {
            return -1;
        }
        return this.transactionId.hashCode();
    }

    public final boolean isByeTransaction() {
        return getMethod().equals("BYE");
    }

    public final boolean isCancelTransaction() {
        return getMethod().equals(Request.CANCEL);
    }

    public final boolean isInviteTransaction() {
        return getMethod().equals("INVITE");
    }

    public abstract boolean isMessagePartOfTransaction(SIPMessage sIPMessage);

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public boolean isReliable() {
        return this.encapsulatedChannel.isReliable();
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public boolean isSecure() {
        return this.encapsulatedChannel.isSecure();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isServerTransaction() {
        return this instanceof SIPServerTransaction;
    }

    public final boolean isTerminated() {
        return getState() == TERMINATED_STATE;
    }

    public boolean passToListener() {
        return this.toListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void raiseErrorEvent(int i2) {
        SIPTransactionErrorEvent sIPTransactionErrorEvent = new SIPTransactionErrorEvent(this, i2);
        synchronized (this.eventListeners) {
            Iterator<SIPTransactionEventListener> iterator2 = this.eventListeners.iterator2();
            while (iterator2.getHasNext()) {
                iterator2.next().transactionErrorEvent(sIPTransactionErrorEvent);
            }
        }
        if (i2 != 3) {
            this.eventListeners.clear();
            setState(TransactionState.TERMINATED);
            if ((this instanceof SIPServerTransaction) && isByeTransaction() && getDialog() != null) {
                ((SIPDialog) getDialog()).setState(SIPDialog.TERMINATED_STATE);
            }
        }
    }

    public void raiseIOExceptionEvent() {
        setState(TransactionState.TERMINATED);
        getSipProvider().handleEvent(new IOExceptionEvent(this, getPeerAddress(), getPeerPort(), getTransport()), this);
    }

    public void releaseSem() {
        try {
            this.toListener = false;
            semRelease();
        } catch (Exception e2) {
            this.sipStack.getStackLogger().logError("Unexpected exception releasing sem", e2);
        }
    }

    public void removeEventListener(SIPTransactionEventListener sIPTransactionEventListener) {
        this.eventListeners.remove(sIPTransactionEventListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void semRelease() {
        try {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("semRelease ]]]]" + ((Object) this));
                this.sipStack.getStackLogger().logStackTrace();
            }
            this.isSemaphoreAquired = false;
            this.semaphore.release();
        } catch (Exception e2) {
            this.sipStack.getStackLogger().logError("Unexpected exception releasing sem", e2);
        }
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    public void sendMessage(SIPMessage sIPMessage) throws IOException {
        try {
            this.encapsulatedChannel.sendMessage(sIPMessage, this.peerInetAddress, this.peerPort);
        } finally {
            startTransactionTimer();
        }
    }

    @Override // gov.nist.javax.sip.stack.MessageChannel
    protected void sendMessage(byte[] bArr, InetAddress inetAddress, int i2, boolean z) throws IOException {
        throw new IOException("Cannot send unparsed message through Transaction Channel!");
    }

    @Override // javax.sip.Transaction
    public void setApplicationData(Object obj) {
        this.applicationData = obj;
    }

    public final void setBranch(String str) {
        this.branch = str;
    }

    public abstract void setDialog(SIPDialog sIPDialog, String str);

    public void setEncapsulatedChannel(MessageChannel messageChannel) {
        this.encapsulatedChannel = messageChannel;
        this.peerInetAddress = messageChannel.getPeerInetAddress();
        this.peerPort = messageChannel.getPeerPort();
    }

    public void setOriginalRequest(SIPRequest sIPRequest) {
        if (this.originalRequest != null && !this.originalRequest.getTransactionId().equals(sIPRequest.getTransactionId())) {
            this.sipStack.removeTransactionHash(this);
        }
        this.originalRequest = sIPRequest;
        this.method = sIPRequest.getMethod();
        this.from = (From) sIPRequest.getFrom();
        this.to = (To) sIPRequest.getTo();
        this.toTag = this.to.getTag();
        this.fromTag = this.from.getTag();
        this.callId = (CallID) sIPRequest.getCallId();
        this.cSeq = sIPRequest.getCSeq().getSeqNumber();
        this.event = (Event) sIPRequest.getHeader("Event");
        this.transactionId = sIPRequest.getTransactionId();
        this.originalRequest.setTransaction(this);
        String branch = sIPRequest.getViaHeaders().getFirst().getBranch();
        if (branch != null) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("Setting Branch id : " + branch);
            }
            setBranch(branch);
        } else {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("Branch id is null - compute TID!" + sIPRequest.encode());
            }
            setBranch(sIPRequest.getTransactionId());
        }
    }

    public void setPassToListener() {
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("setPassToListener()");
        }
        this.toListener = true;
    }

    @Override // javax.sip.Transaction
    public void setRetransmitTimer(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("Retransmit timer must be positive!");
        }
        if (this.transactionTimerStarted.get()) {
            throw new IllegalStateException("Transaction timer is already started");
        }
        this.BASE_TIMER_INTERVAL = i2;
        this.T4 = 5000 / this.BASE_TIMER_INTERVAL;
        this.T2 = 4000 / this.BASE_TIMER_INTERVAL;
        this.TIMER_I = this.T4;
        this.TIMER_K = this.T4;
        this.TIMER_D = 32000 / this.BASE_TIMER_INTERVAL;
    }

    public void setState(TransactionState transactionState) {
        if (this.currentState == TransactionState.COMPLETED && transactionState != TransactionState.TERMINATED && transactionState != TransactionState.CONFIRMED) {
            transactionState = TransactionState.COMPLETED;
        }
        if (this.currentState == TransactionState.CONFIRMED && transactionState != TransactionState.TERMINATED) {
            transactionState = TransactionState.CONFIRMED;
        }
        if (this.currentState != TransactionState.TERMINATED) {
            this.currentState = transactionState;
        } else {
            transactionState = this.currentState;
        }
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("Transaction:setState " + ((Object) transactionState) + " " + ((Object) this) + " branchID = " + getBranch() + " isClient = " + (this instanceof SIPClientTransaction));
            this.sipStack.getStackLogger().logStackTrace();
        }
    }

    protected abstract void startTransactionTimer();

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized boolean testAndSetTransactionTerminatedEvent() {
        boolean z;
        z = !this.terminatedEventDelivered;
        this.terminatedEventDelivered = true;
        return z;
    }
}
