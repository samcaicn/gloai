package gov.nist.javax.sip.stack;

import gov.nist.core.Separators;
import gov.nist.javax.sip.SipStackImpl;
import gov.nist.javax.sip.address.ParameterNames;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public class IOHandler {
    private static String TCP = ParameterNames.TCP;
    private static String TLS = ParameterNames.TLS;
    private SipStackImpl sipStack;
    private Semaphore ioSemaphore = new Semaphore(1);
    private ConcurrentHashMap<String, Socket> socketTable = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: protected */
    public static String makeKey(InetAddress addr, int port) {
        return addr.getHostAddress() + Separators.COLON + port;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IOHandler(SIPTransactionStack sipStack) {
        this.sipStack = (SipStackImpl) sipStack;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void putSocket(String key, Socket sock) {
        this.socketTable.put(key, sock);
    }

    protected Socket getSocket(String key) {
        return this.socketTable.get(key);
    }

    protected void removeSocket(String key) {
        this.socketTable.remove(key);
    }

    private void writeChunks(OutputStream outputStream, byte[] bytes, int length) throws IOException {
        synchronized (outputStream) {
            for (int p = 0; p < length; p += 8192) {
                int chunk = p + 8192 < length ? 8192 : length - p;
                outputStream.write(bytes, p, chunk);
            }
        }
        outputStream.flush();
    }

    public SocketAddress obtainLocalAddress(InetAddress dst, int dstPort, InetAddress localAddress, int localPort) throws IOException {
        String key = makeKey(dst, dstPort);
        Socket clientSock = getSocket(key);
        if (clientSock == null) {
            clientSock = this.sipStack.getNetworkLayer().createSocket(dst, dstPort, localAddress, localPort);
            putSocket(key, clientSock);
        }
        return clientSock.getLocalSocketAddress();
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01f7, code lost:
    
        if (r20.sipStack.isLoggingEnabled() == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01f9, code lost:
    
        r20.sipStack.getStackLogger().logDebug("inaddr = " + r22);
        r20.sipStack.getStackLogger().logDebug("port = " + r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x022d, code lost:
    
        r5 = r20.sipStack.getNetworkLayer().createSSLSocket(r22, r23, r21);
        r0 = (javax.net.ssl.SSLSocket) r5;
        r3 = new gov.nist.javax.sip.stack.HandshakeCompletedListenerImpl((gov.nist.javax.sip.stack.TLSMessageChannel) r27);
        ((gov.nist.javax.sip.stack.TLSMessageChannel) r27).setHandshakeCompletedListener(r3);
        r0.addHandshakeCompletedListener(r3);
        r0.setEnabledProtocols(r20.sipStack.getEnabledProtocols());
        r0.startHandshake();
        r4 = r5.getOutputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0260, code lost:
    
        writeChunks(r4, r25, r15);
        putSocket(r7, r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.net.Socket sendBytes(java.net.InetAddress r21, java.net.InetAddress r22, int r23, java.lang.String r24, byte[] r25, boolean r26, gov.nist.javax.sip.stack.MessageChannel r27) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gov.nist.javax.sip.stack.IOHandler.sendBytes(java.net.InetAddress, java.net.InetAddress, int, java.lang.String, byte[], boolean, gov.nist.javax.sip.stack.MessageChannel):java.net.Socket");
    }

    public void closeAll() {
        Enumeration<Socket> values = this.socketTable.elements();
        while (values.hasMoreElements()) {
            Socket s = values.nextElement();
            try {
                s.close();
            } catch (IOException e) {
            }
        }
    }
}
