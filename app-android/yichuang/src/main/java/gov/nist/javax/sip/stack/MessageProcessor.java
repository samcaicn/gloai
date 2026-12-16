package gov.nist.javax.sip.stack;

import gov.nist.core.Host;
import gov.nist.core.HostPort;
import gov.nist.core.InternalErrorHandler;
import gov.nist.javax.sip.ListeningPointImpl;
import gov.nist.javax.sip.header.Via;
import java.io.IOException;
import java.net.InetAddress;
import java.text.ParseException;
import javax.sip.InvalidArgumentException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class MessageProcessor implements Runnable {
    protected static final String IN6_ADDR_ANY = "::0";
    protected static final String IN_ADDR_ANY = "0.0.0.0";
    private InetAddress ipAddress;
    private ListeningPointImpl listeningPoint;
    private int port;
    private String savedIpAddress;
    private String sentBy;
    private HostPort sentByHostPort;
    private boolean sentBySet;
    protected SIPTransactionStack sipStack;
    protected String transport;

    protected MessageProcessor(String str) {
        this.transport = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MessageProcessor(InetAddress inetAddress, int i2, String str, SIPTransactionStack sIPTransactionStack) {
        this(str);
        initialize(inetAddress, i2, sIPTransactionStack);
    }

    public static int getDefaultPort(String str) {
        return str.equalsIgnoreCase("TLS") ? 5061 : 5060;
    }

    public abstract MessageChannel createMessageChannel(HostPort hostPort) throws IOException;

    public abstract MessageChannel createMessageChannel(InetAddress inetAddress, int i2) throws IOException;

    public abstract int getDefaultTargetPort();

    public InetAddress getIpAddress() {
        return this.ipAddress;
    }

    public ListeningPointImpl getListeningPoint() {
        if (this.listeningPoint == null && getSIPStack().isLoggingEnabled()) {
            getSIPStack().getStackLogger().logError("getListeningPoint" + ((Object) this) + " returning null listeningpoint");
        }
        return this.listeningPoint;
    }

    public abstract int getMaximumMessageSize();

    public int getPort() {
        return this.port;
    }

    public abstract SIPTransactionStack getSIPStack();

    public String getSavedIpAddress() {
        return this.savedIpAddress;
    }

    public String getSentBy() {
        if (this.sentBy == null && this.sentByHostPort != null) {
            this.sentBy = this.sentByHostPort.toString();
        }
        return this.sentBy;
    }

    public String getTransport() {
        return this.transport;
    }

    public Via getViaHeader() {
        try {
            Via via = new Via();
            if (this.sentByHostPort != null) {
                via.setSentBy(this.sentByHostPort);
                via.setTransport(getTransport());
            } else {
                Host host = new Host();
                host.setHostname(getIpAddress().getHostAddress());
                via.setHost(host);
                via.setPort(getPort());
                via.setTransport(getTransport());
            }
            return via;
        } catch (ParseException e2) {
            e2.printStackTrace();
            return null;
        } catch (InvalidArgumentException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public abstract boolean inUse();

    public final void initialize(InetAddress inetAddress, int i2, SIPTransactionStack sIPTransactionStack) {
        this.sipStack = sIPTransactionStack;
        this.savedIpAddress = inetAddress.getHostAddress();
        this.ipAddress = inetAddress;
        this.port = i2;
        this.sentByHostPort = new HostPort();
        this.sentByHostPort.setHost(new Host(inetAddress.getHostAddress()));
        this.sentByHostPort.setPort(i2);
    }

    public abstract boolean isSecure();

    public boolean isSentBySet() {
        return this.sentBySet;
    }

    @Override // java.lang.Runnable
    public abstract void run();

    /* JADX INFO: Access modifiers changed from: protected */
    public void setIpAddress(InetAddress inetAddress) {
        this.sentByHostPort.setHost(new Host(inetAddress.getHostAddress()));
        this.ipAddress = inetAddress;
    }

    public void setListeningPoint(ListeningPointImpl listeningPointImpl) {
        if (getSIPStack().isLoggingEnabled()) {
            getSIPStack().getStackLogger().logDebug("setListeningPoint" + ((Object) this) + " listeningPoint = " + ((Object) listeningPointImpl));
        }
        if (listeningPointImpl.getPort() != getPort()) {
            InternalErrorHandler.handleException("lp mismatch with provider", getSIPStack().getStackLogger());
        }
        this.listeningPoint = listeningPointImpl;
    }

    public void setSentBy(String str) throws ParseException {
        int indexOf = str.indexOf(":");
        if (indexOf == -1) {
            this.sentByHostPort = new HostPort();
            this.sentByHostPort.setHost(new Host(str));
        } else {
            this.sentByHostPort = new HostPort();
            this.sentByHostPort.setHost(new Host(str.substring(0, indexOf)));
            try {
                this.sentByHostPort.setPort(Integer.parseInt(str.substring(indexOf + 1)));
            } catch (NumberFormatException e2) {
                throw new ParseException("Bad format encountered at ", indexOf);
            }
        }
        this.sentBySet = true;
        this.sentBy = str;
    }

    public abstract void start() throws IOException;

    public abstract void stop();
}
