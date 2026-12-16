package gov.nist.javax.sip.stack;

import gov.nist.core.InternalErrorHandler;
import gov.nist.core.NameValueList;
import gov.nist.javax.sip.ClientTransactionExt;
import gov.nist.javax.sip.SIPConstants;
import gov.nist.javax.sip.Utils;
import gov.nist.javax.sip.address.AddressImpl;
import gov.nist.javax.sip.header.Contact;
import gov.nist.javax.sip.header.RecordRoute;
import gov.nist.javax.sip.header.RecordRouteList;
import gov.nist.javax.sip.header.Route;
import gov.nist.javax.sip.header.RouteList;
import gov.nist.javax.sip.header.TimeStamp;
import gov.nist.javax.sip.header.To;
import gov.nist.javax.sip.header.Via;
import gov.nist.javax.sip.header.ViaList;
import gov.nist.javax.sip.message.SIPMessage;
import gov.nist.javax.sip.message.SIPRequest;
import gov.nist.javax.sip.message.SIPResponse;
import gov.nist.javax.sip.stack.SIPTransaction;
import java.io.IOException;
import java.text.ParseException;
import java.util.ListIterator;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import javax.sip.ClientTransaction;
import javax.sip.Dialog;
import javax.sip.DialogState;
import javax.sip.InvalidArgumentException;
import javax.sip.ObjectInUseException;
import javax.sip.SipException;
import javax.sip.Timeout;
import javax.sip.TimeoutEvent;
import javax.sip.TransactionState;
import javax.sip.address.Hop;
import javax.sip.address.SipURI;
import javax.sip.address.URI;
import javax.sip.message.Request;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class SIPClientTransaction extends SIPTransaction implements ServerResponseInterface, ClientTransaction, ClientTransactionExt {
    private int callingStateTimeoutCount;
    private SIPDialog defaultDialog;
    private SIPRequest lastRequest;
    private Hop nextHop;
    private boolean notifyOnRetransmit;
    private transient ServerResponseInterface respondTo;
    private ConcurrentHashMap<String, SIPDialog> sipDialogs;
    private boolean timeoutIfStillInCallingState;
    private String viaHost;
    private int viaPort;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
    public class TransactionTimer extends SIPStackTimerTask {
        public TransactionTimer() {
        }

        @Override // gov.nist.javax.sip.stack.SIPStackTimerTask
        protected void runTask() {
            SIPClientTransaction clientTransaction = SIPClientTransaction.this;
            SIPTransactionStack sipStack = clientTransaction.sipStack;
            if (clientTransaction.isTerminated()) {
                if (sipStack.isLoggingEnabled()) {
                    sipStack.getStackLogger().logDebug("removing  = " + clientTransaction + " isReliable " + clientTransaction.isReliable());
                }
                sipStack.removeTransaction(clientTransaction);
                try {
                    cancel();
                } catch (IllegalStateException e) {
                    if (!sipStack.isAlive()) {
                        return;
                    }
                }
                if (!sipStack.cacheClientConnections && clientTransaction.isReliable()) {
                    MessageChannel messageChannel = clientTransaction.getMessageChannel();
                    int newUseCount = messageChannel.useCount - 1;
                    messageChannel.useCount = newUseCount;
                    if (newUseCount <= 0) {
                        TimerTask myTimer = new SIPTransaction.LingerTimer();
                        sipStack.getTimer().schedule(myTimer, 8000L);
                        return;
                    }
                    return;
                }
                if (sipStack.isLoggingEnabled() && clientTransaction.isReliable()) {
                    int useCount = clientTransaction.getMessageChannel().useCount;
                    if (sipStack.isLoggingEnabled()) {
                        sipStack.getStackLogger().logDebug("Client Use Count = " + useCount);
                        return;
                    }
                    return;
                }
                return;
            }
            clientTransaction.fireTimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SIPClientTransaction(SIPTransactionStack newSIPStack, MessageChannel newChannelToUse) {
        super(newSIPStack, newChannelToUse);
        setBranch(Utils.getInstance().generateBranchId());
        this.messageProcessor = newChannelToUse.messageProcessor;
        setEncapsulatedChannel(newChannelToUse);
        this.notifyOnRetransmit = false;
        this.timeoutIfStillInCallingState = false;
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("Creating clientTransaction " + this);
            this.sipStack.getStackLogger().logStackTrace();
        }
        this.sipDialogs = new ConcurrentHashMap<>();
    }

    public void setResponseInterface(ServerResponseInterface newRespondTo) {
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("Setting response interface for " + this + " to " + newRespondTo);
            if (newRespondTo == null) {
                this.sipStack.getStackLogger().logStackTrace();
                this.sipStack.getStackLogger().logDebug("WARNING -- setting to null!");
            }
        }
        this.respondTo = newRespondTo;
    }

    public MessageChannel getRequestChannel() {
        return this;
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction
    public boolean isMessagePartOfTransaction(SIPMessage messageToTest) {
        ViaList viaHeaders = messageToTest.getViaHeaders();
        String messageBranch = viaHeaders.mo92getFirst().getBranch();
        boolean rfc3261Compliant = getBranch() != null && messageBranch != null && getBranch().toLowerCase().startsWith(SIPConstants.BRANCH_MAGIC_COOKIE_LOWER_CASE) && messageBranch.toLowerCase().startsWith(SIPConstants.BRANCH_MAGIC_COOKIE_LOWER_CASE);
        if (TransactionState.COMPLETED == getState()) {
            if (rfc3261Compliant) {
                boolean transactionMatches = getBranch().equalsIgnoreCase(viaHeaders.mo92getFirst().getBranch()) && getMethod().equals(messageToTest.getCSeq().getMethod());
                return transactionMatches;
            }
            boolean transactionMatches2 = getBranch().equals(messageToTest.getTransactionId());
            return transactionMatches2;
        }
        if (isTerminated()) {
            return false;
        }
        if (rfc3261Compliant) {
            if (viaHeaders == null || !getBranch().equalsIgnoreCase(viaHeaders.mo92getFirst().getBranch())) {
                return false;
            }
            boolean transactionMatches3 = getOriginalRequest().getCSeq().getMethod().equals(messageToTest.getCSeq().getMethod());
            return transactionMatches3;
        }
        if (getBranch() != null) {
            boolean transactionMatches4 = getBranch().equalsIgnoreCase(messageToTest.getTransactionId());
            return transactionMatches4;
        }
        boolean transactionMatches5 = getOriginalRequest().getTransactionId().equalsIgnoreCase(messageToTest.getTransactionId());
        return transactionMatches5;
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction, gov.nist.javax.sip.stack.MessageChannel
    public void sendMessage(SIPMessage messageToSend) throws IOException {
        try {
            SIPRequest transactionRequest = (SIPRequest) messageToSend;
            Via topVia = transactionRequest.getViaHeaders().mo92getFirst();
            try {
                topVia.setBranch(getBranch());
            } catch (ParseException e) {
            }
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("Sending Message " + messageToSend);
                this.sipStack.getStackLogger().logDebug("TransactionState " + getState());
            }
            if ((TransactionState.PROCEEDING == getState() || TransactionState.CALLING == getState()) && transactionRequest.getMethod().equals("ACK")) {
                if (isReliable()) {
                    setState(TransactionState.TERMINATED);
                } else {
                    setState(TransactionState.COMPLETED);
                }
                super.sendMessage(transactionRequest);
                return;
            }
            try {
                this.lastRequest = transactionRequest;
                if (getState() == null) {
                    setOriginalRequest(transactionRequest);
                    if (transactionRequest.getMethod().equals("INVITE")) {
                        setState(TransactionState.CALLING);
                    } else if (transactionRequest.getMethod().equals("ACK")) {
                        setState(TransactionState.TERMINATED);
                    } else {
                        setState(TransactionState.TRYING);
                    }
                    if (!isReliable()) {
                        enableRetransmissionTimer();
                    }
                    if (isInviteTransaction()) {
                        enableTimeoutTimer(64);
                    } else {
                        enableTimeoutTimer(64);
                    }
                }
                super.sendMessage(transactionRequest);
            } catch (IOException e2) {
                setState(TransactionState.TERMINATED);
                throw e2;
            }
        } finally {
            this.isMapped = true;
            startTransactionTimer();
        }
    }

    @Override // gov.nist.javax.sip.stack.ServerResponseInterface
    public synchronized void processResponse(SIPResponse transactionResponse, MessageChannel sourceChannel, SIPDialog dialog) {
        if (getState() == null) {
            return;
        }
        if ((TransactionState.COMPLETED == getState() || TransactionState.TERMINATED == getState()) && transactionResponse.getStatusCode() / 100 == 1) {
            return;
        }
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("processing " + transactionResponse.getFirstLine() + "current state = " + getState());
            this.sipStack.getStackLogger().logDebug("dialog = " + dialog);
        }
        this.lastResponse = transactionResponse;
        try {
            if (isInviteTransaction()) {
                inviteClientTransaction(transactionResponse, sourceChannel, dialog);
            } else {
                nonInviteClientTransaction(transactionResponse, sourceChannel, dialog);
            }
        } catch (IOException ex) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logException(ex);
            }
            setState(TransactionState.TERMINATED);
            raiseErrorEvent(2);
        }
    }

    private void nonInviteClientTransaction(SIPResponse transactionResponse, MessageChannel sourceChannel, SIPDialog sipDialog) throws IOException {
        int statusCode = transactionResponse.getStatusCode();
        if (TransactionState.TRYING == getState()) {
            if (statusCode / 100 == 1) {
                setState(TransactionState.PROCEEDING);
                enableRetransmissionTimer(8);
                enableTimeoutTimer(64);
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, sipDialog);
                    return;
                } else {
                    semRelease();
                    return;
                }
            }
            if (200 <= statusCode && statusCode <= 699) {
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, sipDialog);
                } else {
                    semRelease();
                }
                if (!isReliable()) {
                    setState(TransactionState.COMPLETED);
                    enableTimeoutTimer(this.TIMER_K);
                    return;
                } else {
                    setState(TransactionState.TERMINATED);
                    return;
                }
            }
            return;
        }
        if (TransactionState.PROCEEDING == getState()) {
            if (statusCode / 100 == 1) {
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, sipDialog);
                    return;
                } else {
                    semRelease();
                    return;
                }
            }
            if (200 <= statusCode && statusCode <= 699) {
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, sipDialog);
                } else {
                    semRelease();
                }
                disableRetransmissionTimer();
                disableTimeoutTimer();
                if (!isReliable()) {
                    setState(TransactionState.COMPLETED);
                    enableTimeoutTimer(this.TIMER_K);
                    return;
                } else {
                    setState(TransactionState.TERMINATED);
                    return;
                }
            }
            return;
        }
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug(" Not sending response to TU! " + getState());
        }
        semRelease();
    }

    private void inviteClientTransaction(SIPResponse transactionResponse, MessageChannel sourceChannel, SIPDialog dialog) throws IOException {
        int statusCode = transactionResponse.getStatusCode();
        if (TransactionState.TERMINATED == getState()) {
            boolean ackAlreadySent = false;
            if (dialog != null && dialog.isAckSeen() && dialog.getLastAckSent() != null && dialog.getLastAckSent().getCSeq().getSeqNumber() == transactionResponse.getCSeq().getSeqNumber() && transactionResponse.getFromTag().equals(dialog.getLastAckSent().getFromTag())) {
                ackAlreadySent = true;
            }
            if (dialog != null && ackAlreadySent && transactionResponse.getCSeq().getMethod().equals(dialog.getMethod())) {
                try {
                    if (this.sipStack.isLoggingEnabled()) {
                        this.sipStack.getStackLogger().logDebug("resending ACK");
                    }
                    dialog.resendAck();
                } catch (SipException e) {
                }
            }
            return;
        }
        if (TransactionState.CALLING == getState()) {
            if (statusCode / 100 == 2) {
                disableRetransmissionTimer();
                disableTimeoutTimer();
                setState(TransactionState.TERMINATED);
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, dialog);
                    return;
                }
                return;
            }
            if (statusCode / 100 == 1) {
                disableRetransmissionTimer();
                disableTimeoutTimer();
                setState(TransactionState.PROCEEDING);
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, dialog);
                    return;
                }
                return;
            }
            if (300 <= statusCode && statusCode <= 699) {
                try {
                    sendMessage((SIPRequest) createErrorAck());
                } catch (Exception ex) {
                    this.sipStack.getStackLogger().logError("Unexpected Exception sending ACK -- sending error AcK ", ex);
                }
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, dialog);
                }
                if (getDialog() != null && ((SIPDialog) getDialog()).isBackToBackUserAgent()) {
                    ((SIPDialog) getDialog()).releaseAckSem();
                }
                if (!isReliable()) {
                    setState(TransactionState.COMPLETED);
                    enableTimeoutTimer(this.TIMER_D);
                    return;
                } else {
                    setState(TransactionState.TERMINATED);
                    return;
                }
            }
            return;
        }
        if (TransactionState.PROCEEDING == getState()) {
            if (statusCode / 100 == 1) {
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, dialog);
                    return;
                }
                return;
            }
            if (statusCode / 100 == 2) {
                setState(TransactionState.TERMINATED);
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, dialog);
                    return;
                }
                return;
            }
            if (300 <= statusCode && statusCode <= 699) {
                try {
                    sendMessage((SIPRequest) createErrorAck());
                } catch (Exception ex2) {
                    InternalErrorHandler.handleException(ex2);
                }
                if (getDialog() != null) {
                    ((SIPDialog) getDialog()).releaseAckSem();
                }
                if (!isReliable()) {
                    setState(TransactionState.COMPLETED);
                    enableTimeoutTimer(this.TIMER_D);
                } else {
                    setState(TransactionState.TERMINATED);
                }
                if (this.respondTo != null) {
                    this.respondTo.processResponse(transactionResponse, this, dialog);
                    return;
                }
                return;
            }
            return;
        }
        if (TransactionState.COMPLETED == getState() && 300 <= statusCode && statusCode <= 699) {
            try {
                try {
                    sendMessage((SIPRequest) createErrorAck());
                } catch (Exception ex3) {
                    InternalErrorHandler.handleException(ex3);
                }
            } finally {
                semRelease();
            }
        }
    }

    @Override // javax.sip.ClientTransaction
    public void sendRequest() throws SipException {
        SIPDialog dialog;
        SIPRequest sipRequest = getOriginalRequest();
        if (getState() != null) {
            throw new SipException("Request already sent");
        }
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("sendRequest() " + sipRequest);
        }
        try {
            sipRequest.checkHeaders();
            if (getMethod().equals("SUBSCRIBE") && sipRequest.getHeader("Expires") == null && this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logWarning("Expires header missing in outgoing subscribe -- Notifier will assume implied value on event package");
            }
            try {
                if (getOriginalRequest().getMethod().equals(Request.CANCEL) && this.sipStack.isCancelClientTransactionChecked()) {
                    SIPClientTransaction ct = (SIPClientTransaction) this.sipStack.findCancelTransaction(getOriginalRequest(), false);
                    if (ct == null) {
                        throw new SipException("Could not find original tx to cancel. RFC 3261 9.1");
                    }
                    if (ct.getState() == null) {
                        throw new SipException("State is null no provisional response yet -- cannot cancel RFC 3261 9.1");
                    }
                    if (!ct.getMethod().equals("INVITE")) {
                        throw new SipException("Cannot cancel non-invite requests RFC 3261 9.1");
                    }
                } else if (getOriginalRequest().getMethod().equals("BYE") || getOriginalRequest().getMethod().equals("NOTIFY")) {
                    SIPDialog dialog2 = this.sipStack.getDialog(getOriginalRequest().getDialogId(false));
                    if (getSipProvider().isAutomaticDialogSupportEnabled() && dialog2 != null) {
                        throw new SipException("Dialog is present and AutomaticDialogSupport is enabled for  the provider -- Send the Request using the Dialog.sendRequest(transaction)");
                    }
                }
                if (getMethod().equals("INVITE") && (dialog = getDefaultDialog()) != null && dialog.isBackToBackUserAgent() && !dialog.takeAckSem()) {
                    throw new SipException("Failed to take ACK semaphore");
                }
                this.isMapped = true;
                sendMessage(sipRequest);
            } catch (IOException ex) {
                setState(TransactionState.TERMINATED);
                throw new SipException("IO Error sending request", ex);
            }
        } catch (ParseException ex2) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logError("missing required header");
            }
            throw new SipException(ex2.getMessage());
        }
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction
    protected void fireRetransmissionTimer() {
        try {
            if (getState() != null && this.isMapped) {
                boolean inv = isInviteTransaction();
                TransactionState s = getState();
                if (!inv || TransactionState.CALLING != s) {
                    if (inv) {
                        return;
                    }
                    if (TransactionState.TRYING != s && TransactionState.PROCEEDING != s) {
                        return;
                    }
                }
                if (this.lastRequest != null) {
                    if (this.sipStack.generateTimeStampHeader && this.lastRequest.getHeader("Timestamp") != null) {
                        long milisec = System.currentTimeMillis();
                        TimeStamp timeStamp = new TimeStamp();
                        try {
                            timeStamp.setTimeStamp((float) milisec);
                        } catch (InvalidArgumentException ex) {
                            InternalErrorHandler.handleException(ex);
                        }
                        this.lastRequest.setHeader(timeStamp);
                    }
                    super.sendMessage(this.lastRequest);
                    if (this.notifyOnRetransmit) {
                        TimeoutEvent txTimeout = new TimeoutEvent(getSipProvider(), this, Timeout.RETRANSMIT);
                        getSipProvider().handleEvent(txTimeout, this);
                    }
                    if (this.timeoutIfStillInCallingState && getState() == TransactionState.CALLING) {
                        this.callingStateTimeoutCount--;
                        if (this.callingStateTimeoutCount == 0) {
                            TimeoutEvent timeoutEvent = new TimeoutEvent(getSipProvider(), this, Timeout.RETRANSMIT);
                            getSipProvider().handleEvent(timeoutEvent, this);
                            this.timeoutIfStillInCallingState = false;
                        }
                    }
                }
            }
        } catch (IOException e) {
            raiseIOExceptionEvent();
            raiseErrorEvent(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gov.nist.javax.sip.stack.SIPTransaction
    public void fireTimeoutTimer() {
        SIPClientTransaction inviteTx;
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("fireTimeoutTimer " + this);
        }
        SIPDialog dialog = (SIPDialog) getDialog();
        if (TransactionState.CALLING == getState() || TransactionState.TRYING == getState() || TransactionState.PROCEEDING == getState()) {
            if (dialog != null && (dialog.getState() == null || dialog.getState() == DialogState.EARLY)) {
                getSIPStack();
                if (SIPTransactionStack.isDialogCreated(getOriginalRequest().getMethod())) {
                    dialog.delete();
                }
            } else if (dialog != null && getOriginalRequest().getMethod().equalsIgnoreCase("BYE") && dialog.isTerminatedOnBye()) {
                dialog.delete();
            }
        }
        if (TransactionState.COMPLETED != getState()) {
            raiseErrorEvent(1);
            if (getOriginalRequest().getMethod().equalsIgnoreCase(Request.CANCEL) && (inviteTx = (SIPClientTransaction) getOriginalRequest().getInviteTransaction()) != null) {
                if ((inviteTx.getState() == TransactionState.CALLING || inviteTx.getState() == TransactionState.PROCEEDING) && inviteTx.getDialog() != null) {
                    inviteTx.setState(TransactionState.TERMINATED);
                    return;
                }
                return;
            }
            return;
        }
        setState(TransactionState.TERMINATED);
    }

    @Override // javax.sip.ClientTransaction
    public Request createCancel() throws SipException {
        SIPRequest originalRequest = getOriginalRequest();
        if (originalRequest == null) {
            throw new SipException("Bad state " + getState());
        }
        if (!originalRequest.getMethod().equals("INVITE")) {
            throw new SipException("Only INIVTE may be cancelled");
        }
        if (originalRequest.getMethod().equalsIgnoreCase("ACK")) {
            throw new SipException("Cannot Cancel ACK!");
        }
        SIPRequest cancelRequest = originalRequest.createCancelRequest();
        cancelRequest.setInviteTransaction(this);
        return cancelRequest;
    }

    @Override // javax.sip.ClientTransaction
    public Request createAck() throws SipException {
        SIPRequest originalRequest = getOriginalRequest();
        if (originalRequest == null) {
            throw new SipException("bad state " + getState());
        }
        if (getMethod().equalsIgnoreCase("ACK")) {
            throw new SipException("Cannot ACK an ACK!");
        }
        if (this.lastResponse == null) {
            throw new SipException("bad Transaction state");
        }
        if (this.lastResponse.getStatusCode() < 200) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("lastResponse = " + this.lastResponse);
            }
            throw new SipException("Cannot ACK a provisional response!");
        }
        SIPRequest ackRequest = originalRequest.createAckRequest((To) this.lastResponse.getTo());
        RecordRouteList recordRouteList = this.lastResponse.getRecordRouteHeaders();
        if (recordRouteList == null) {
            if (this.lastResponse.getContactHeaders() != null && this.lastResponse.getStatusCode() / 100 != 3) {
                Contact contact = this.lastResponse.getContactHeaders().mo92getFirst();
                URI uri = (URI) contact.getAddress().getURI().clone();
                ackRequest.setRequestURI(uri);
            }
            return ackRequest;
        }
        ackRequest.removeHeader("Route");
        RouteList routeList = new RouteList();
        ListIterator<RecordRoute> li = recordRouteList.listIterator(recordRouteList.size());
        while (li.hasPrevious()) {
            RecordRoute rr = li.previous();
            Route route = new Route();
            route.setAddress((AddressImpl) ((AddressImpl) rr.getAddress()).clone());
            route.setParameters((NameValueList) rr.getParameters().clone());
            routeList.add((RouteList) route);
        }
        Contact contact2 = null;
        if (this.lastResponse.getContactHeaders() != null) {
            Contact contact3 = this.lastResponse.getContactHeaders().mo92getFirst();
            contact2 = contact3;
        }
        if (!((SipURI) routeList.mo92getFirst().getAddress().getURI()).hasLrParam()) {
            Route route2 = null;
            if (contact2 != null) {
                route2 = new Route();
                route2.setAddress((AddressImpl) ((AddressImpl) contact2.getAddress()).clone());
            }
            Route firstRoute = routeList.mo92getFirst();
            routeList.m94removeFirst();
            URI uri2 = firstRoute.getAddress().getURI();
            ackRequest.setRequestURI(uri2);
            if (route2 != null) {
                routeList.add((RouteList) route2);
            }
            ackRequest.addHeader(routeList);
        } else if (contact2 != null) {
            URI uri3 = (URI) contact2.getAddress().getURI().clone();
            ackRequest.setRequestURI(uri3);
            ackRequest.addHeader(routeList);
        }
        return ackRequest;
    }

    private final Request createErrorAck() throws SipException, ParseException {
        SIPRequest originalRequest = getOriginalRequest();
        if (originalRequest == null) {
            throw new SipException("bad state " + getState());
        }
        if (!getMethod().equals("INVITE")) {
            throw new SipException("Can only ACK an INVITE!");
        }
        if (this.lastResponse == null) {
            throw new SipException("bad Transaction state");
        }
        if (this.lastResponse.getStatusCode() < 200) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logDebug("lastResponse = " + this.lastResponse);
            }
            throw new SipException("Cannot ACK a provisional response!");
        }
        return originalRequest.createErrorAck((To) this.lastResponse.getTo());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setViaPort(int port) {
        this.viaPort = port;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setViaHost(String host) {
        this.viaHost = host;
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction, gov.nist.javax.sip.stack.MessageChannel
    public int getViaPort() {
        return this.viaPort;
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction, gov.nist.javax.sip.stack.MessageChannel
    public String getViaHost() {
        return this.viaHost;
    }

    public Via getOutgoingViaHeader() {
        return getMessageProcessor().getViaHeader();
    }

    public void clearState() {
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction
    public void setState(TransactionState newState) {
        if (newState == TransactionState.TERMINATED && isReliable() && !getSIPStack().cacheClientConnections) {
            this.collectionTime = 64;
        }
        if (super.getState() != TransactionState.COMPLETED && (newState == TransactionState.COMPLETED || newState == TransactionState.TERMINATED)) {
            this.sipStack.decrementActiveClientTransactionCount();
        }
        super.setState(newState);
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction
    protected void startTransactionTimer() {
        if (this.transactionTimerStarted.compareAndSet(false, true)) {
            TimerTask myTimer = new TransactionTimer();
            if (this.sipStack.getTimer() != null) {
                this.sipStack.getTimer().schedule(myTimer, this.BASE_TIMER_INTERVAL, this.BASE_TIMER_INTERVAL);
            }
        }
    }

    @Override // javax.sip.Transaction
    public void terminate() throws ObjectInUseException {
        setState(TransactionState.TERMINATED);
    }

    public boolean checkFromTag(SIPResponse sipResponse) {
        String originalFromTag = ((SIPRequest) getRequest()).getFromTag();
        if (this.defaultDialog != null) {
            if ((originalFromTag == null) ^ (sipResponse.getFrom().getTag() == null)) {
                if (this.sipStack.isLoggingEnabled()) {
                    this.sipStack.getStackLogger().logDebug("From tag mismatch -- dropping response");
                }
                return false;
            }
            if (originalFromTag != null && !originalFromTag.equalsIgnoreCase(sipResponse.getFrom().getTag())) {
                if (this.sipStack.isLoggingEnabled()) {
                    this.sipStack.getStackLogger().logDebug("From tag mismatch -- dropping response");
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:21:0x0050, B:23:0x0054, B:25:0x005a, B:27:0x0068, B:29:0x0070, B:31:0x0080, B:34:0x0087, B:36:0x0090, B:38:0x0098, B:40:0x00aa, B:42:0x00df, B:47:0x00b2, B:48:0x00a0, B:49:0x00c3, B:50:0x00ca, B:51:0x00cb, B:53:0x00d1), top: B:20:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2 A[Catch: all -> 0x00e1, TryCatch #0 {, blocks: (B:21:0x0050, B:23:0x0054, B:25:0x005a, B:27:0x0068, B:29:0x0070, B:31:0x0080, B:34:0x0087, B:36:0x0090, B:38:0x0098, B:40:0x00aa, B:42:0x00df, B:47:0x00b2, B:48:0x00a0, B:49:0x00c3, B:50:0x00ca, B:51:0x00cb, B:53:0x00d1), top: B:20:0x0050 }] */
    @Override // gov.nist.javax.sip.stack.ServerResponseInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void processResponse(gov.nist.javax.sip.message.SIPResponse r10, gov.nist.javax.sip.stack.MessageChannel r11) {
        /*
            r9 = this;
            r0 = 0
            javax.sip.header.CSeqHeader r1 = r10.getCSeq()
            java.lang.String r1 = r1.getMethod()
            r2 = 0
            java.lang.String r2 = r10.getDialogId(r2)
            java.lang.String r3 = "CANCEL"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L27
            gov.nist.javax.sip.message.SIPRequest r3 = r9.lastRequest
            if (r3 == 0) goto L27
            gov.nist.javax.sip.message.SIPRequest r3 = r9.lastRequest
            java.lang.Object r3 = r3.getInviteTransaction()
            gov.nist.javax.sip.stack.SIPClientTransaction r3 = (gov.nist.javax.sip.stack.SIPClientTransaction) r3
            if (r3 == 0) goto L26
            gov.nist.javax.sip.stack.SIPDialog r0 = r3.defaultDialog
        L26:
            goto L2b
        L27:
            gov.nist.javax.sip.stack.SIPDialog r0 = r9.getDialog(r2)
        L2b:
            if (r0 != 0) goto Le7
            int r3 = r10.getStatusCode()
            r4 = 100
            if (r3 <= r4) goto Le4
            r4 = 300(0x12c, float:4.2E-43)
            if (r3 >= r4) goto Le4
            java.lang.String r4 = r10.getToTag()
            if (r4 != 0) goto L47
            gov.nist.javax.sip.stack.SIPTransactionStack r4 = r9.sipStack
            boolean r4 = r4.isRfc2543Supported()
            if (r4 == 0) goto Le4
        L47:
            gov.nist.javax.sip.stack.SIPTransactionStack r4 = r9.sipStack
            boolean r4 = gov.nist.javax.sip.stack.SIPTransactionStack.isDialogCreated(r1)
            if (r4 == 0) goto Le4
            monitor-enter(r9)
            gov.nist.javax.sip.stack.SIPDialog r4 = r9.defaultDialog     // Catch: java.lang.Throwable -> Le1
            if (r4 == 0) goto Lcb
            java.lang.String r4 = r10.getFromTag()     // Catch: java.lang.Throwable -> Le1
            if (r4 == 0) goto Lc3
            gov.nist.javax.sip.stack.SIPDialog r4 = r9.defaultDialog     // Catch: java.lang.Throwable -> Le1
            gov.nist.javax.sip.message.SIPResponse r4 = r4.getLastResponse()     // Catch: java.lang.Throwable -> Le1
            gov.nist.javax.sip.stack.SIPDialog r5 = r9.defaultDialog     // Catch: java.lang.Throwable -> Le1
            java.lang.String r5 = r5.getDialogId()     // Catch: java.lang.Throwable -> Le1
            if (r4 == 0) goto La0
            java.lang.String r6 = "SUBSCRIBE"
            boolean r6 = r1.equals(r6)     // Catch: java.lang.Throwable -> Le1
            if (r6 == 0) goto L87
            javax.sip.header.CSeqHeader r6 = r4.getCSeq()     // Catch: java.lang.Throwable -> Le1
            java.lang.String r6 = r6.getMethod()     // Catch: java.lang.Throwable -> Le1
            java.lang.String r7 = "NOTIFY"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> Le1
            if (r6 == 0) goto L87
            boolean r6 = r5.equals(r2)     // Catch: java.lang.Throwable -> Le1
            if (r6 == 0) goto L87
            goto La0
        L87:
            gov.nist.javax.sip.stack.SIPTransactionStack r6 = r9.sipStack     // Catch: java.lang.Throwable -> Le1
            gov.nist.javax.sip.stack.SIPDialog r6 = r6.getDialog(r2)     // Catch: java.lang.Throwable -> Le1
            r0 = r6
            if (r0 != 0) goto La8
            gov.nist.javax.sip.stack.SIPDialog r6 = r9.defaultDialog     // Catch: java.lang.Throwable -> Le1
            boolean r6 = r6.isAssigned()     // Catch: java.lang.Throwable -> Le1
            if (r6 == 0) goto La8
            gov.nist.javax.sip.stack.SIPTransactionStack r6 = r9.sipStack     // Catch: java.lang.Throwable -> Le1
            gov.nist.javax.sip.stack.SIPDialog r6 = r6.createDialog(r9, r10)     // Catch: java.lang.Throwable -> Le1
            r0 = r6
            goto La8
        La0:
            gov.nist.javax.sip.stack.SIPDialog r6 = r9.defaultDialog     // Catch: java.lang.Throwable -> Le1
            r6.setLastResponse(r9, r10)     // Catch: java.lang.Throwable -> Le1
            gov.nist.javax.sip.stack.SIPDialog r6 = r9.defaultDialog     // Catch: java.lang.Throwable -> Le1
            r0 = r6
        La8:
            if (r0 == 0) goto Lb2
            java.lang.String r6 = r0.getDialogId()     // Catch: java.lang.Throwable -> Le1
            r9.setDialog(r0, r6)     // Catch: java.lang.Throwable -> Le1
            goto Lc2
        Lb2:
            gov.nist.javax.sip.stack.SIPTransactionStack r6 = r9.sipStack     // Catch: java.lang.Throwable -> Le1
            gov.nist.core.StackLogger r6 = r6.getStackLogger()     // Catch: java.lang.Throwable -> Le1
            java.lang.String r7 = "dialog is unexpectedly null"
            java.lang.NullPointerException r8 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> Le1
            r8.<init>()     // Catch: java.lang.Throwable -> Le1
            r6.logError(r7, r8)     // Catch: java.lang.Throwable -> Le1
        Lc2:
            goto Ldf
        Lc3:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Le1
            java.lang.String r5 = "Response without from-tag"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Le1
            throw r4     // Catch: java.lang.Throwable -> Le1
        Lcb:
            gov.nist.javax.sip.stack.SIPTransactionStack r4 = r9.sipStack     // Catch: java.lang.Throwable -> Le1
            boolean r4 = r4.isAutomaticDialogSupportEnabled     // Catch: java.lang.Throwable -> Le1
            if (r4 == 0) goto Ldf
            gov.nist.javax.sip.stack.SIPTransactionStack r4 = r9.sipStack     // Catch: java.lang.Throwable -> Le1
            gov.nist.javax.sip.stack.SIPDialog r4 = r4.createDialog(r9, r10)     // Catch: java.lang.Throwable -> Le1
            r0 = r4
            java.lang.String r4 = r0.getDialogId()     // Catch: java.lang.Throwable -> Le1
            r9.setDialog(r0, r4)     // Catch: java.lang.Throwable -> Le1
        Ldf:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Le1
            goto Le6
        Le1:
            r4 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> Le1
            throw r4
        Le4:
            gov.nist.javax.sip.stack.SIPDialog r0 = r9.defaultDialog
        Le6:
            goto Lea
        Le7:
            r0.setLastResponse(r9, r10)
        Lea:
            r9.processResponse(r10, r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.stack.SIPClientTransaction.processResponse(gov.nist.javax.sip.message.SIPResponse, gov.nist.javax.sip.stack.MessageChannel):void");
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction, javax.sip.Transaction
    public Dialog getDialog() {
        Dialog retval = null;
        if (this.lastResponse != null && this.lastResponse.getFromTag() != null && this.lastResponse.getToTag() != null && this.lastResponse.getStatusCode() != 100) {
            String dialogId = this.lastResponse.getDialogId(false);
            retval = getDialog(dialogId);
        }
        if (retval == null) {
            retval = this.defaultDialog;
        }
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug(" sipDialogs =  " + this.sipDialogs + " default dialog " + this.defaultDialog + " retval " + retval);
        }
        return retval;
    }

    public SIPDialog getDialog(String dialogId) {
        SIPDialog retval = this.sipDialogs.get(dialogId);
        return retval;
    }

    @Override // gov.nist.javax.sip.stack.SIPTransaction
    public void setDialog(SIPDialog sipDialog, String dialogId) {
        if (this.sipStack.isLoggingEnabled()) {
            this.sipStack.getStackLogger().logDebug("setDialog: " + dialogId + "sipDialog = " + sipDialog);
        }
        if (sipDialog == null) {
            if (this.sipStack.isLoggingEnabled()) {
                this.sipStack.getStackLogger().logError("NULL DIALOG!!");
            }
            throw new NullPointerException("bad dialog null");
        }
        if (this.defaultDialog == null) {
            this.defaultDialog = sipDialog;
            if (getMethod().equals("INVITE") && getSIPStack().maxForkTime != 0) {
                getSIPStack().addForkedClientTransaction(this);
            }
        }
        if (dialogId != null && sipDialog.getDialogId() != null) {
            this.sipDialogs.put(dialogId, sipDialog);
        }
    }

    public SIPDialog getDefaultDialog() {
        return this.defaultDialog;
    }

    public void setNextHop(Hop hop) {
        this.nextHop = hop;
    }

    @Override // javax.sip.ClientTransaction
    public Hop getNextHop() {
        return this.nextHop;
    }

    @Override // javax.sip.ClientTransaction
    public void setNotifyOnRetransmit(boolean notifyOnRetransmit) {
        this.notifyOnRetransmit = notifyOnRetransmit;
    }

    public boolean isNotifyOnRetransmit() {
        return this.notifyOnRetransmit;
    }

    @Override // javax.sip.ClientTransaction
    public void alertIfStillInCallingStateBy(int count) {
        this.timeoutIfStillInCallingState = true;
        this.callingStateTimeoutCount = count;
    }
}
