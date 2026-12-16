package gov.nist.core.net;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLSocket;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface NetworkLayer {
    DatagramSocket createDatagramSocket() throws SocketException;

    DatagramSocket createDatagramSocket(int i2, InetAddress inetAddress) throws SocketException;

    SSLServerSocket createSSLServerSocket(int i2, int i3, InetAddress inetAddress) throws IOException;

    SSLSocket createSSLSocket(InetAddress inetAddress, int i2) throws IOException;

    SSLSocket createSSLSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2) throws IOException;

    ServerSocket createServerSocket(int i2, int i3, InetAddress inetAddress) throws IOException;

    Socket createSocket(InetAddress inetAddress, int i2) throws IOException;

    Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2) throws IOException;

    Socket createSocket(InetAddress inetAddress, int i2, InetAddress inetAddress2, int i3) throws IOException;
}
