package sun.net.ftp.impl;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectStreamConstants;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;
import sun.net.TelnetInputStream;
import sun.net.TelnetOutputStream;
import sun.net.ftp.FtpClient;
import sun.net.ftp.FtpDirEntry;
import sun.net.ftp.FtpDirParser;
import sun.net.ftp.FtpProtocolException;
import sun.net.ftp.FtpReplyCode;
import sun.security.util.DerValue;
import sun.util.logging.PlatformLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FtpClient extends sun.net.ftp.FtpClient {
    private static String[] MDTMformats;
    private static SimpleDateFormat[] dateFormats;
    private static int defaultConnectTimeout;
    private static int defaultSoTimeout;
    private static String encoding;
    private static Pattern epsvPat;
    private static Pattern pasvPat;
    private static Pattern[] patterns;
    private static Pattern transPat;
    private InputStream in;
    private String lastFileName;
    private Socket oldSocket;
    private PrintStream out;
    private Proxy proxy;
    private Socket server;
    private InetSocketAddress serverAddr;
    private SSLSocketFactory sslFact;
    private String welcomeMsg;
    private static final PlatformLogger logger = PlatformLogger.getLogger("sun.net.ftp.FtpClient");
    private static String[] patStrings = {"([\\-ld](?:[r\\-][w\\-][x\\-]){3})\\s*\\d+ (\\w+)\\s*(\\w+)\\s*(\\d+)\\s*([A-Z][a-z][a-z]\\s*\\d+)\\s*(\\d\\d:\\d\\d)\\s*(\\p{Print}*)", "([\\-ld](?:[r\\-][w\\-][x\\-]){3})\\s*\\d+ (\\w+)\\s*(\\w+)\\s*(\\d+)\\s*([A-Z][a-z][a-z]\\s*\\d+)\\s*(\\d{4})\\s*(\\p{Print}*)", "(\\d{2}/\\d{2}/\\d{4})\\s*(\\d{2}:\\d{2}[ap])\\s*((?:[0-9,]+)|(?:<DIR>))\\s*(\\p{Graph}*)", "(\\d{2}-\\d{2}-\\d{2})\\s*(\\d{2}:\\d{2}[AP]M)\\s*((?:[0-9,]+)|(?:<DIR>))\\s*(\\p{Graph}*)"};
    private static int[][] patternGroups = {new int[]{7, 4, 5, 6, 0, 1, 2, 3}, new int[]{7, 4, 5, 0, 6, 1, 2, 3}, new int[]{4, 3, 1, 2, 0, 0, 0, 0}, new int[]{4, 3, 1, 2, 0, 0, 0, 0}};
    private static Pattern linkp = Pattern.compile("(\\p{Print}+) \\-\\> (\\p{Print}+)$");
    private int readTimeout = -1;
    private int connectTimeout = -1;
    private boolean replyPending = false;
    private boolean loggedIn = false;
    private boolean useCrypto = false;
    private Vector<String> serverResponse = new Vector<>(1);
    private FtpReplyCode lastReplyCode = null;
    private final boolean passiveMode = true;
    private FtpClient.TransferType type = FtpClient.TransferType.BINARY;
    private long restartOffset = 0;
    private long lastTransSize = -1;
    private DateFormat df = DateFormat.getDateInstance(2, Locale.US);
    private FtpDirParser parser = new DefaultParser();
    private FtpDirParser mlsxParser = new MLSxParser();

    static {
        encoding = "ISO8859_1";
        final int[] vals = {0, 0};
        final String[] encs = {null};
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: sun.net.ftp.impl.FtpClient.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                vals[0] = Integer.getInteger("sun.net.client.defaultReadTimeout", 0).intValue();
                vals[1] = Integer.getInteger("sun.net.client.defaultConnectTimeout", 0).intValue();
                encs[0] = System.getProperty("file.encoding", "ISO8859_1");
                return null;
            }
        });
        if (vals[0] == 0) {
            defaultSoTimeout = -1;
        } else {
            defaultSoTimeout = vals[0];
        }
        if (vals[1] == 0) {
            defaultConnectTimeout = -1;
        } else {
            defaultConnectTimeout = vals[1];
        }
        encoding = encs[0];
        try {
            if (!isASCIISuperset(encoding)) {
                encoding = "ISO8859_1";
            }
        } catch (Exception e) {
            encoding = "ISO8859_1";
        }
        patterns = new Pattern[patStrings.length];
        for (int i = 0; i < patStrings.length; i++) {
            patterns[i] = Pattern.compile(patStrings[i]);
        }
        transPat = null;
        epsvPat = null;
        pasvPat = null;
        MDTMformats = new String[]{"yyyyMMddHHmmss.SSS", "yyyyMMddHHmmss"};
        dateFormats = new SimpleDateFormat[MDTMformats.length];
        for (int i2 = 0; i2 < MDTMformats.length; i2++) {
            dateFormats[i2] = new SimpleDateFormat(MDTMformats[i2]);
            dateFormats[i2].setTimeZone(TimeZone.getTimeZone("GMT"));
        }
    }

    private static boolean isASCIISuperset(String encoding2) throws Exception {
        byte[] chkB = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, ObjectStreamConstants.TC_REFERENCE, ObjectStreamConstants.TC_CLASSDESC, ObjectStreamConstants.TC_OBJECT, ObjectStreamConstants.TC_STRING, ObjectStreamConstants.TC_ARRAY, ObjectStreamConstants.TC_CLASS, ObjectStreamConstants.TC_BLOCKDATA, ObjectStreamConstants.TC_ENDBLOCKDATA, ObjectStreamConstants.TC_RESET, ObjectStreamConstants.TC_BLOCKDATALONG, 45, 95, 46, 33, 126, 42, 39, 40, 41, 59, 47, 63, 58, DerValue.TAG_APPLICATION, 38, 61, 43, 36, 44};
        byte[] b = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_.!~*'();/?:@&=+$,".getBytes(encoding2);
        return Arrays.equals(b, chkB);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class DefaultParser implements FtpDirParser {
        private DefaultParser() {
        }

        @Override // sun.net.ftp.FtpDirParser
        public FtpDirEntry parseLine(String line) {
            Date d;
            Date d2;
            char c;
            FtpDirEntry.Type type;
            Calendar now = Calendar.getInstance();
            int year = now.get(1);
            String fdate = null;
            boolean dir = false;
            String groupname = null;
            String username = null;
            String permstring = null;
            String filename = null;
            String time = null;
            String fsize = null;
            for (int j = 0; j < FtpClient.patterns.length; j++) {
                Matcher m = FtpClient.patterns[j].matcher(line);
                if (m.find()) {
                    filename = m.group(FtpClient.patternGroups[j][0]);
                    fsize = m.group(FtpClient.patternGroups[j][1]);
                    fdate = m.group(FtpClient.patternGroups[j][2]);
                    if (FtpClient.patternGroups[j][4] > 0) {
                        fdate = fdate + ", " + m.group(FtpClient.patternGroups[j][4]);
                    } else if (FtpClient.patternGroups[j][3] > 0) {
                        fdate = fdate + ", " + String.valueOf(year);
                    }
                    if (FtpClient.patternGroups[j][3] > 0) {
                        time = m.group(FtpClient.patternGroups[j][3]);
                    }
                    if (FtpClient.patternGroups[j][5] > 0) {
                        permstring = m.group(FtpClient.patternGroups[j][5]);
                        dir = permstring.startsWith("d");
                    }
                    if (FtpClient.patternGroups[j][6] > 0) {
                        username = m.group(FtpClient.patternGroups[j][6]);
                    }
                    if (FtpClient.patternGroups[j][7] > 0) {
                        groupname = m.group(FtpClient.patternGroups[j][7]);
                    }
                    if ("<DIR>".equals(fsize)) {
                        fsize = null;
                        dir = true;
                    }
                }
            }
            if (filename != null) {
                try {
                    d = FtpClient.this.df.parse(fdate);
                } catch (Exception e) {
                    d = null;
                }
                if (d != null && time != null) {
                    int c2 = time.indexOf(":");
                    now.setTime(d);
                    now.set(10, Integer.parseInt(time.substring(0, c2)));
                    now.set(12, Integer.parseInt(time.substring(c2 + 1)));
                    d2 = now.getTime();
                } else {
                    d2 = d;
                }
                Matcher m2 = FtpClient.linkp.matcher(filename);
                if (!m2.find()) {
                    c = 1;
                } else {
                    c = 1;
                    filename = m2.group(1);
                }
                int[] iArr = new int[2];
                int i = 3;
                iArr[c] = 3;
                iArr[0] = 3;
                boolean[][] perms = (boolean[][]) Array.newInstance(Boolean.TYPE, iArr);
                int i2 = 0;
                while (i2 < i) {
                    Calendar now2 = now;
                    int j2 = 0;
                    while (j2 < i) {
                        String permstring2 = permstring;
                        perms[i2][j2] = permstring.charAt((i2 * 3) + j2) != '-';
                        j2++;
                        permstring = permstring2;
                        i = 3;
                    }
                    i2++;
                    now = now2;
                    i = 3;
                }
                FtpDirEntry file = new FtpDirEntry(filename);
                file.setUser(username).setGroup(groupname);
                file.setSize(Long.parseLong(fsize)).setLastModified(d2);
                file.setPermissions(perms);
                if (dir) {
                    type = FtpDirEntry.Type.DIR;
                } else {
                    type = line.charAt(0) == 'l' ? FtpDirEntry.Type.LINK : FtpDirEntry.Type.FILE;
                }
                file.setType(type);
                return file;
            }
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class MLSxParser implements FtpDirParser {
        private SimpleDateFormat df;

        private MLSxParser() {
            this.df = new SimpleDateFormat("yyyyMMddhhmmss");
        }

        @Override // sun.net.ftp.FtpDirParser
        public FtpDirEntry parseLine(String line) {
            String name;
            String line2;
            String s;
            int i = line.lastIndexOf(";");
            if (i > 0) {
                name = line.substring(i + 1).trim();
                line2 = line.substring(0, i);
            } else {
                name = line.trim();
                line2 = String.EMPTY;
            }
            FtpDirEntry file = new FtpDirEntry(name);
            while (!line2.isEmpty()) {
                int i2 = line2.indexOf(";");
                if (i2 > 0) {
                    s = line2.substring(0, i2);
                    line2 = line2.substring(i2 + 1);
                } else {
                    s = line2;
                    line2 = String.EMPTY;
                }
                int i3 = s.indexOf("=");
                if (i3 > 0) {
                    String fact = s.substring(0, i3);
                    String value = s.substring(i3 + 1);
                    file.addFact(fact, value);
                }
            }
            String s2 = file.getFact("Size");
            if (s2 != null) {
                file.setSize(Long.parseLong(s2));
            }
            String s3 = file.getFact("Modify");
            if (s3 != null) {
                Date d = null;
                try {
                    d = this.df.parse(s3);
                } catch (ParseException e) {
                }
                if (d != null) {
                    file.setLastModified(d);
                }
            }
            String s4 = file.getFact("Create");
            if (s4 != null) {
                Date d2 = null;
                try {
                    d2 = this.df.parse(s4);
                } catch (ParseException e2) {
                }
                if (d2 != null) {
                    file.setCreated(d2);
                }
            }
            String s5 = file.getFact("Type");
            if (s5 != null) {
                if (s5.equalsIgnoreCase("file")) {
                    file.setType(FtpDirEntry.Type.FILE);
                }
                if (s5.equalsIgnoreCase("dir")) {
                    file.setType(FtpDirEntry.Type.DIR);
                }
                if (s5.equalsIgnoreCase("cdir")) {
                    file.setType(FtpDirEntry.Type.CDIR);
                }
                if (s5.equalsIgnoreCase("pdir")) {
                    file.setType(FtpDirEntry.Type.PDIR);
                }
            }
            return file;
        }
    }

    private void getTransferSize() {
        this.lastTransSize = -1L;
        String response = getLastResponseString();
        if (transPat == null) {
            transPat = Pattern.compile("150 Opening .*\\((\\d+) bytes\\).");
        }
        Matcher m = transPat.matcher(response);
        if (m.find()) {
            String s = m.group(1);
            this.lastTransSize = Long.parseLong(s);
        }
    }

    private void getTransferName() {
        this.lastFileName = null;
        String response = getLastResponseString();
        int i = response.indexOf("unique file name:");
        int e = response.lastIndexOf(41);
        if (i >= 0) {
            this.lastFileName = response.substring(i + 17, e);
        }
    }

    private int readServerResponse() throws IOException {
        int code;
        StringBuffer replyBuf = new StringBuffer(32);
        int continuingCode = -1;
        this.serverResponse.setSize(0);
        while (true) {
            int read = this.in.read();
            int c = read;
            if (read != -1) {
                if (c == 13) {
                    int read2 = this.in.read();
                    c = read2;
                    if (read2 != 10) {
                        replyBuf.append('\r');
                    }
                }
                replyBuf.append((char) c);
                if (c != 10) {
                    continue;
                }
            }
            String response = replyBuf.toString();
            replyBuf.setLength(0);
            if (logger.isLoggable(PlatformLogger.Level.FINEST)) {
                logger.finest("Server [" + ((Object) this.serverAddr) + "] --> " + response);
            }
            if (response.length() == 0) {
                code = -1;
            } else {
                try {
                    code = Integer.parseInt(response.substring(0, 3));
                } catch (NumberFormatException e) {
                    code = -1;
                } catch (StringIndexOutOfBoundsException e2) {
                }
            }
            this.serverResponse.addElement(response);
            if (continuingCode != -1) {
                if (code == continuingCode && (response.length() < 4 || response.charAt(3) != '-')) {
                    break;
                }
            } else {
                if (response.length() < 4 || response.charAt(3) != '-') {
                    break;
                }
                continuingCode = code;
            }
        }
        return code;
    }

    private void sendServer(String cmd) {
        this.out.print(cmd);
        if (logger.isLoggable(PlatformLogger.Level.FINEST)) {
            logger.finest("Server [" + ((Object) this.serverAddr) + "] <-- " + cmd);
        }
    }

    private String getResponseString() {
        return this.serverResponse.elementAt(0);
    }

    private Vector<String> getResponseStrings() {
        return this.serverResponse;
    }

    private boolean readReply() throws IOException {
        this.lastReplyCode = FtpReplyCode.find(readServerResponse());
        if (this.lastReplyCode.isPositivePreliminary()) {
            this.replyPending = true;
            return true;
        }
        if (this.lastReplyCode.isPositiveCompletion() || this.lastReplyCode.isPositiveIntermediate()) {
            if (this.lastReplyCode == FtpReplyCode.CLOSING_DATA_CONNECTION) {
                getTransferName();
            }
            return true;
        }
        return false;
    }

    private boolean issueCommand(String cmd) throws IOException, FtpProtocolException {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected");
        }
        if (this.replyPending) {
            try {
                completePending();
            } catch (FtpProtocolException e) {
            }
        }
        if (cmd.indexOf(10) != -1) {
            FtpProtocolException ex = new FtpProtocolException("Illegal FTP command");
            ex.initCause(new IllegalArgumentException("Illegal carriage return"));
            throw ex;
        }
        sendServer(cmd + "\r\n");
        return readReply();
    }

    private void issueCommandCheck(String cmd) throws FtpProtocolException, IOException {
        if (!issueCommand(cmd)) {
            throw new FtpProtocolException(cmd + ":" + getResponseString(), getLastReplyCode());
        }
    }

    private Socket openPassiveDataConnection(String cmd) throws FtpProtocolException, IOException {
        InetSocketAddress dest;
        Socket s;
        if (issueCommand("EPSV ALL")) {
            issueCommandCheck("EPSV");
            String serverAnswer = getResponseString();
            if (epsvPat == null) {
                epsvPat = Pattern.compile("^229 .* \\(\\|\\|\\|(\\d+)\\|\\)");
            }
            Matcher m = epsvPat.matcher(serverAnswer);
            if (!m.find()) {
                throw new FtpProtocolException("EPSV failed : " + serverAnswer);
            }
            String s2 = m.group(1);
            int port = Integer.parseInt(s2);
            InetAddress add = this.server.getInetAddress();
            if (add != null) {
                dest = new InetSocketAddress(add, port);
            } else {
                dest = InetSocketAddress.createUnresolved(this.serverAddr.getHostName(), port);
            }
        } else {
            issueCommandCheck("PASV");
            String serverAnswer2 = getResponseString();
            if (pasvPat == null) {
                pasvPat = Pattern.compile("227 .* \\(?(\\d{1,3},\\d{1,3},\\d{1,3},\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)?");
            }
            Matcher m2 = pasvPat.matcher(serverAnswer2);
            if (!m2.find()) {
                throw new FtpProtocolException("PASV failed : " + serverAnswer2);
            }
            int port2 = (Integer.parseInt(m2.group(2)) << 8) + Integer.parseInt(m2.group(3));
            String s3 = m2.group(1).replace(',', '.');
            dest = new InetSocketAddress(s3, port2);
        }
        if (this.proxy != null) {
            if (this.proxy.type() == Proxy.Type.SOCKS) {
                s = (Socket) AccessController.doPrivileged(new PrivilegedAction<Socket>() { // from class: sun.net.ftp.impl.FtpClient.2
                    @Override // java.security.PrivilegedAction
                    public Socket run() {
                        return new Socket(FtpClient.this.proxy);
                    }
                });
            } else {
                s = new Socket(Proxy.NO_PROXY);
            }
        } else {
            s = new Socket();
        }
        InetAddress serverAddress = (InetAddress) AccessController.doPrivileged(new PrivilegedAction<InetAddress>() { // from class: sun.net.ftp.impl.FtpClient.3
            @Override // java.security.PrivilegedAction
            public InetAddress run() {
                return FtpClient.this.server.getLocalAddress();
            }
        });
        s.bind(new InetSocketAddress(serverAddress, 0));
        if (this.connectTimeout >= 0) {
            s.connect(dest, this.connectTimeout);
        } else if (defaultConnectTimeout > 0) {
            s.connect(dest, defaultConnectTimeout);
        } else {
            s.connect(dest);
        }
        if (this.readTimeout >= 0) {
            s.setSoTimeout(this.readTimeout);
        } else if (defaultSoTimeout > 0) {
            s.setSoTimeout(defaultSoTimeout);
        }
        if (this.useCrypto) {
            try {
                s = this.sslFact.createSocket(s, dest.getHostName(), dest.getPort(), true);
            } catch (Exception e) {
                throw new FtpProtocolException("Can't open secure data channel: " + ((Object) e));
            }
        }
        if (!issueCommand(cmd)) {
            s.close();
            if (getLastReplyCode() == FtpReplyCode.FILE_UNAVAILABLE) {
                throw new FileNotFoundException(cmd);
            }
            throw new FtpProtocolException(cmd + ":" + getResponseString(), getLastReplyCode());
        }
        return s;
    }

    private Socket openDataConnection(String cmd) throws FtpProtocolException, IOException {
        try {
            return openPassiveDataConnection(cmd);
        } catch (FtpProtocolException e) {
            String errmsg = e.getMessage();
            if (!errmsg.startsWith("PASV") && !errmsg.startsWith("EPSV")) {
                throw e;
            }
            if (this.proxy != null && this.proxy.type() == Proxy.Type.SOCKS) {
                throw new FtpProtocolException("Passive mode failed");
            }
            ServerSocket portSocket = new ServerSocket(0, 1, this.server.getLocalAddress());
            try {
                InetAddress myAddress = portSocket.getInetAddress();
                if (myAddress.isAnyLocalAddress()) {
                    myAddress = this.server.getLocalAddress();
                }
                String portCmd = "EPRT |" + (myAddress instanceof Inet6Address ? "2" : "1") + "|" + myAddress.getHostAddress() + "|" + portSocket.getLocalPort() + "|";
                if (!issueCommand(portCmd) || !issueCommand(cmd)) {
                    String portCmd2 = "PORT ";
                    byte[] addr = myAddress.getAddress();
                    for (byte b : addr) {
                        portCmd2 = portCmd2 + (b & Character.DIRECTIONALITY_UNDEFINED) + ",";
                    }
                    issueCommandCheck(portCmd2 + ((portSocket.getLocalPort() >>> 8) & 255) + "," + (portSocket.getLocalPort() & 255));
                    issueCommandCheck(cmd);
                }
                if (this.connectTimeout >= 0) {
                    portSocket.setSoTimeout(this.connectTimeout);
                } else if (defaultConnectTimeout > 0) {
                    portSocket.setSoTimeout(defaultConnectTimeout);
                }
                Socket clientSocket = portSocket.accept();
                if (this.readTimeout >= 0) {
                    clientSocket.setSoTimeout(this.readTimeout);
                } else if (defaultSoTimeout > 0) {
                    clientSocket.setSoTimeout(defaultSoTimeout);
                }
                portSocket.close();
                if (this.useCrypto) {
                    try {
                        return this.sslFact.createSocket(clientSocket, this.serverAddr.getHostName(), this.serverAddr.getPort(), true);
                    } catch (Exception ex) {
                        throw new IOException(ex.getLocalizedMessage());
                    }
                }
                return clientSocket;
            } catch (Throwable th) {
                portSocket.close();
                throw th;
            }
        }
    }

    private InputStream createInputStream(InputStream in) {
        if (this.type == FtpClient.TransferType.ASCII) {
            return new TelnetInputStream(in, false);
        }
        return in;
    }

    private OutputStream createOutputStream(OutputStream out) {
        if (this.type == FtpClient.TransferType.ASCII) {
            return new TelnetOutputStream(out, false);
        }
        return out;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected FtpClient() {
    }

    public static sun.net.ftp.FtpClient create() {
        return new FtpClient();
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient enablePassiveMode(boolean passive) {
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public boolean isPassiveModeEnabled() {
        return true;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient setConnectTimeout(int timeout) {
        this.connectTimeout = timeout;
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient setReadTimeout(int timeout) {
        this.readTimeout = timeout;
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public int getReadTimeout() {
        return this.readTimeout;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient setProxy(Proxy p) {
        this.proxy = p;
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public Proxy getProxy() {
        return this.proxy;
    }

    private void tryConnect(InetSocketAddress dest, int timeout) throws IOException {
        if (isConnected()) {
            disconnect();
        }
        this.server = doConnect(dest, timeout);
        try {
            this.out = new PrintStream((OutputStream) new BufferedOutputStream(this.server.getOutputStream()), true, encoding);
            this.in = new BufferedInputStream(this.server.getInputStream());
        } catch (UnsupportedEncodingException e) {
            throw new InternalError(encoding + "encoding not found", e);
        }
    }

    private Socket doConnect(InetSocketAddress dest, int timeout) throws IOException {
        Socket s;
        if (this.proxy != null) {
            if (this.proxy.type() == Proxy.Type.SOCKS) {
                s = (Socket) AccessController.doPrivileged(new PrivilegedAction<Socket>() { // from class: sun.net.ftp.impl.FtpClient.4
                    @Override // java.security.PrivilegedAction
                    public Socket run() {
                        return new Socket(FtpClient.this.proxy);
                    }
                });
            } else {
                s = new Socket(Proxy.NO_PROXY);
            }
        } else {
            s = new Socket();
        }
        if (timeout >= 0) {
            s.connect(dest, timeout);
        } else if (this.connectTimeout >= 0) {
            s.connect(dest, this.connectTimeout);
        } else if (defaultConnectTimeout > 0) {
            s.connect(dest, defaultConnectTimeout);
        } else {
            s.connect(dest);
        }
        if (this.readTimeout >= 0) {
            s.setSoTimeout(this.readTimeout);
        } else if (defaultSoTimeout > 0) {
            s.setSoTimeout(defaultSoTimeout);
        }
        return s;
    }

    private void disconnect() throws IOException {
        if (isConnected()) {
            this.server.close();
        }
        this.server = null;
        this.in = null;
        this.out = null;
        this.lastTransSize = -1L;
        this.lastFileName = null;
        this.restartOffset = 0L;
        this.welcomeMsg = null;
        this.lastReplyCode = null;
        this.serverResponse.setSize(0);
    }

    @Override // sun.net.ftp.FtpClient
    public boolean isConnected() {
        return this.server != null;
    }

    @Override // sun.net.ftp.FtpClient
    public SocketAddress getServerAddress() {
        if (this.server == null) {
            return null;
        }
        return this.server.getRemoteSocketAddress();
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient connect(SocketAddress dest) throws FtpProtocolException, IOException {
        return connect(dest, -1);
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient connect(SocketAddress dest, int timeout) throws FtpProtocolException, IOException {
        if (!(dest instanceof InetSocketAddress)) {
            throw new IllegalArgumentException("Wrong address type");
        }
        this.serverAddr = (InetSocketAddress) dest;
        tryConnect(this.serverAddr, timeout);
        if (!readReply()) {
            throw new FtpProtocolException("Welcome message: " + getResponseString(), this.lastReplyCode);
        }
        this.welcomeMsg = getResponseString().substring(4);
        return this;
    }

    private void tryLogin(String user, char[] password) throws FtpProtocolException, IOException {
        issueCommandCheck("USER " + user);
        if (this.lastReplyCode == FtpReplyCode.NEED_PASSWORD && password != null && password.length > 0) {
            issueCommandCheck("PASS " + String.valueOf(password));
        }
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient login(String user, char[] password) throws FtpProtocolException, IOException {
        if (!isConnected()) {
            throw new FtpProtocolException("Not connected yet", FtpReplyCode.BAD_SEQUENCE);
        }
        if (user == null || user.length() == 0) {
            throw new IllegalArgumentException("User name can't be null or empty");
        }
        tryLogin(user, password);
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < this.serverResponse.size(); i++) {
            String l = this.serverResponse.elementAt(i);
            if (l != null) {
                if (l.length() >= 4 && l.startsWith("230")) {
                    l = l.substring(4);
                }
                sb.append(l);
            }
        }
        this.welcomeMsg = sb.toString();
        this.loggedIn = true;
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient login(String user, char[] password, String account) throws FtpProtocolException, IOException {
        if (!isConnected()) {
            throw new FtpProtocolException("Not connected yet", FtpReplyCode.BAD_SEQUENCE);
        }
        if (user == null || user.length() == 0) {
            throw new IllegalArgumentException("User name can't be null or empty");
        }
        tryLogin(user, password);
        if (this.lastReplyCode == FtpReplyCode.NEED_ACCOUNT) {
            issueCommandCheck("ACCT " + account);
        }
        StringBuffer sb = new StringBuffer();
        if (this.serverResponse != null) {
            Iterator<String> it = this.serverResponse.iterator();
            while (it.hasNext()) {
                String l = it.next();
                if (l != null) {
                    if (l.length() >= 4 && l.startsWith("230")) {
                        l = l.substring(4);
                    }
                    sb.append(l);
                }
            }
        }
        this.welcomeMsg = sb.toString();
        this.loggedIn = true;
        return this;
    }

    @Override // sun.net.ftp.FtpClient, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (isConnected()) {
            try {
                issueCommand("QUIT");
            } catch (FtpProtocolException e) {
            }
            this.loggedIn = false;
        }
        disconnect();
    }

    @Override // sun.net.ftp.FtpClient
    public boolean isLoggedIn() {
        return this.loggedIn;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient changeDirectory(String remoteDirectory) throws FtpProtocolException, IOException {
        if (remoteDirectory == null || String.EMPTY.equals(remoteDirectory)) {
            throw new IllegalArgumentException("directory can't be null or empty");
        }
        issueCommandCheck("CWD " + remoteDirectory);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient changeToParentDirectory() throws FtpProtocolException, IOException {
        issueCommandCheck("CDUP");
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public String getWorkingDirectory() throws FtpProtocolException, IOException {
        issueCommandCheck("PWD");
        String answ = getResponseString();
        if (!answ.startsWith("257")) {
            return null;
        }
        return answ.substring(5, answ.lastIndexOf(34));
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient setRestartOffset(long offset) {
        if (offset < 0) {
            throw new IllegalArgumentException("offset can't be negative");
        }
        this.restartOffset = offset;
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient getFile(String name, OutputStream local) throws FtpProtocolException, IOException {
        if (this.restartOffset > 0) {
            try {
                Socket s = openDataConnection("REST " + this.restartOffset);
                this.restartOffset = 0L;
                issueCommandCheck("RETR " + name);
                getTransferSize();
                InputStream remote = createInputStream(s.getInputStream());
                byte[] buf = new byte[1500 * 10];
                while (true) {
                    int l = remote.read(buf);
                    if (l < 0) {
                        break;
                    }
                    if (l > 0) {
                        local.write(buf, 0, l);
                    }
                }
                remote.close();
            } catch (Throwable th) {
                this.restartOffset = 0L;
                throw th;
            }
        } else {
            Socket s2 = openDataConnection("RETR " + name);
            getTransferSize();
            InputStream remote2 = createInputStream(s2.getInputStream());
            byte[] buf2 = new byte[1500 * 10];
            while (true) {
                int l2 = remote2.read(buf2);
                if (l2 < 0) {
                    break;
                }
                if (l2 > 0) {
                    local.write(buf2, 0, l2);
                }
            }
            remote2.close();
        }
        return completePending();
    }

    @Override // sun.net.ftp.FtpClient
    public InputStream getFileStream(String name) throws FtpProtocolException, IOException {
        if (this.restartOffset > 0) {
            try {
                Socket s = openDataConnection("REST " + this.restartOffset);
                if (s == null) {
                    return null;
                }
                issueCommandCheck("RETR " + name);
                getTransferSize();
                return createInputStream(s.getInputStream());
            } finally {
                this.restartOffset = 0L;
            }
        }
        Socket s2 = openDataConnection("RETR " + name);
        if (s2 == null) {
            return null;
        }
        getTransferSize();
        return createInputStream(s2.getInputStream());
    }

    @Override // sun.net.ftp.FtpClient
    public OutputStream putFileStream(String name, boolean unique) throws FtpProtocolException, IOException {
        String cmd = unique ? "STOU " : "STOR ";
        Socket s = openDataConnection(cmd + name);
        if (s == null) {
            return null;
        }
        boolean bm = this.type == FtpClient.TransferType.BINARY;
        return new TelnetOutputStream(s.getOutputStream(), bm);
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient putFile(String name, InputStream local, boolean unique) throws FtpProtocolException, IOException {
        String cmd = unique ? "STOU " : "STOR ";
        if (this.type == FtpClient.TransferType.BINARY) {
            Socket s = openDataConnection(cmd + name);
            OutputStream remote = createOutputStream(s.getOutputStream());
            byte[] buf = new byte[1500 * 10];
            while (true) {
                int l = local.read(buf);
                if (l < 0) {
                    break;
                }
                if (l > 0) {
                    remote.write(buf, 0, l);
                }
            }
            remote.close();
        }
        return completePending();
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient appendFile(String name, InputStream local) throws FtpProtocolException, IOException {
        Socket s = openDataConnection("APPE " + name);
        OutputStream remote = createOutputStream(s.getOutputStream());
        byte[] buf = new byte[1500 * 10];
        while (true) {
            int l = local.read(buf);
            if (l >= 0) {
                if (l > 0) {
                    remote.write(buf, 0, l);
                }
            } else {
                remote.close();
                return completePending();
            }
        }
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient rename(String from, String to) throws FtpProtocolException, IOException {
        issueCommandCheck("RNFR " + from);
        issueCommandCheck("RNTO " + to);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient deleteFile(String name) throws FtpProtocolException, IOException {
        issueCommandCheck("DELE " + name);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient makeDirectory(String name) throws FtpProtocolException, IOException {
        issueCommandCheck("MKD " + name);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient removeDirectory(String name) throws FtpProtocolException, IOException {
        issueCommandCheck("RMD " + name);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient noop() throws FtpProtocolException, IOException {
        issueCommandCheck("NOOP");
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public String getStatus(String name) throws FtpProtocolException, IOException {
        issueCommandCheck(name == null ? "STAT" : "STAT " + name);
        Vector<String> resp = getResponseStrings();
        StringBuffer sb = new StringBuffer();
        for (int i = 1; i < resp.size() - 1; i++) {
            sb.append(resp.get(i));
        }
        return sb.toString();
    }

    @Override // sun.net.ftp.FtpClient
    public List<String> getFeatures() throws FtpProtocolException, IOException {
        ArrayList<String> features = new ArrayList<>();
        issueCommandCheck("FEAT");
        Vector<String> resp = getResponseStrings();
        for (int i = 1; i < resp.size() - 1; i++) {
            String s = resp.get(i);
            features.add(s.substring(1, s.length() - 1));
        }
        return features;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient abort() throws FtpProtocolException, IOException {
        issueCommandCheck("ABOR");
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient completePending() throws FtpProtocolException, IOException {
        while (this.replyPending) {
            this.replyPending = false;
            if (!readReply()) {
                throw new FtpProtocolException(getLastResponseString(), this.lastReplyCode);
            }
        }
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient reInit() throws FtpProtocolException, IOException {
        issueCommandCheck("REIN");
        this.loggedIn = false;
        if (this.useCrypto && (this.server instanceof SSLSocket)) {
            SSLSession session = ((SSLSocket) this.server).getSession();
            session.invalidate();
            this.server = this.oldSocket;
            this.oldSocket = null;
            try {
                this.out = new PrintStream((OutputStream) new BufferedOutputStream(this.server.getOutputStream()), true, encoding);
                this.in = new BufferedInputStream(this.server.getInputStream());
            } catch (UnsupportedEncodingException e) {
                throw new InternalError(encoding + "encoding not found", e);
            }
        }
        this.useCrypto = false;
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient setType(FtpClient.TransferType type) throws FtpProtocolException, IOException {
        String cmd = "NOOP";
        this.type = type;
        if (type == FtpClient.TransferType.ASCII) {
            cmd = "TYPE A";
        }
        if (type == FtpClient.TransferType.BINARY) {
            cmd = "TYPE I";
        }
        if (type == FtpClient.TransferType.EBCDIC) {
            cmd = "TYPE E";
        }
        issueCommandCheck(cmd);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public InputStream list(String path) throws FtpProtocolException, IOException {
        Socket s = openDataConnection(path == null ? "LIST" : "LIST " + path);
        if (s != null) {
            return createInputStream(s.getInputStream());
        }
        return null;
    }

    @Override // sun.net.ftp.FtpClient
    public InputStream nameList(String path) throws FtpProtocolException, IOException {
        Socket s = openDataConnection(path == null ? "NLST" : "NLST " + path);
        if (s != null) {
            return createInputStream(s.getInputStream());
        }
        return null;
    }

    @Override // sun.net.ftp.FtpClient
    public long getSize(String path) throws FtpProtocolException, IOException {
        if (path == null || path.length() == 0) {
            throw new IllegalArgumentException("path can't be null or empty");
        }
        issueCommandCheck("SIZE " + path);
        if (this.lastReplyCode == FtpReplyCode.FILE_STATUS) {
            String s = getResponseString();
            return Long.parseLong(s.substring(4, s.length() - 1));
        }
        return -1L;
    }

    @Override // sun.net.ftp.FtpClient
    public Date getLastModified(String path) throws FtpProtocolException, IOException {
        issueCommandCheck("MDTM " + path);
        if (this.lastReplyCode == FtpReplyCode.FILE_STATUS) {
            String s = getResponseString().substring(4);
            Date d = null;
            for (SimpleDateFormat dateFormat : dateFormats) {
                try {
                    d = dateFormat.parse(s);
                } catch (ParseException e) {
                }
                if (d != null) {
                    return d;
                }
            }
            return null;
        }
        return null;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient setDirParser(FtpDirParser p) {
        this.parser = p;
        return this;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class FtpFileIterator implements Iterator<FtpDirEntry>, Closeable {
        private FtpDirParser fparser;
        private BufferedReader in;
        private FtpDirEntry nextFile = null;
        private boolean eof = false;

        public FtpFileIterator(FtpDirParser p, BufferedReader in) {
            this.in = null;
            this.fparser = null;
            this.in = in;
            this.fparser = p;
            readNext();
        }

        private void readNext() {
            String line;
            this.nextFile = null;
            if (this.eof) {
                return;
            }
            do {
                try {
                    line = this.in.readLine();
                    if (line != null) {
                        this.nextFile = this.fparser.parseLine(line);
                        if (this.nextFile != null) {
                            return;
                        }
                    }
                } catch (IOException e) {
                }
            } while (line != null);
            this.in.close();
            this.eof = true;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextFile != null;
        }

        @Override // java.util.Iterator
        public FtpDirEntry next() {
            FtpDirEntry ret = this.nextFile;
            readNext();
            return ret;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Not supported yet.");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.in != null && !this.eof) {
                this.in.close();
            }
            this.eof = true;
            this.nextFile = null;
        }
    }

    @Override // sun.net.ftp.FtpClient
    public Iterator<FtpDirEntry> listFiles(String path) throws FtpProtocolException, IOException {
        String str;
        Socket s = null;
        if (path == null) {
            str = "MLSD";
        } else {
            try {
                str = "MLSD " + path;
            } catch (FtpProtocolException e) {
            }
        }
        s = openDataConnection(str);
        if (s != null) {
            BufferedReader sin = new BufferedReader(new InputStreamReader(s.getInputStream()));
            return new FtpFileIterator(this.mlsxParser, sin);
        }
        Socket s2 = openDataConnection(path == null ? "LIST" : "LIST " + path);
        if (s2 != null) {
            BufferedReader sin2 = new BufferedReader(new InputStreamReader(s2.getInputStream()));
            return new FtpFileIterator(this.parser, sin2);
        }
        return null;
    }

    private boolean sendSecurityData(byte[] buf) throws IOException, FtpProtocolException {
        BASE64Encoder encoder = new BASE64Encoder();
        String s = encoder.encode(buf);
        return issueCommand("ADAT " + s);
    }

    private byte[] getSecurityData() {
        String s = getLastResponseString();
        if (s.substring(4, 9).equalsIgnoreCase("ADAT=")) {
            BASE64Decoder decoder = new BASE64Decoder();
            try {
                return decoder.decodeBuffer(s.substring(9, s.length() - 1));
            } catch (IOException e) {
                return null;
            }
        }
        return null;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient useKerberos() throws FtpProtocolException, IOException {
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public String getWelcomeMsg() {
        return this.welcomeMsg;
    }

    @Override // sun.net.ftp.FtpClient
    public FtpReplyCode getLastReplyCode() {
        return this.lastReplyCode;
    }

    @Override // sun.net.ftp.FtpClient
    public String getLastResponseString() {
        StringBuffer sb = new StringBuffer();
        if (this.serverResponse != null) {
            Iterator<String> it = this.serverResponse.iterator();
            while (it.hasNext()) {
                String l = it.next();
                if (l != null) {
                    sb.append(l);
                }
            }
        }
        return sb.toString();
    }

    @Override // sun.net.ftp.FtpClient
    public long getLastTransferSize() {
        return this.lastTransSize;
    }

    @Override // sun.net.ftp.FtpClient
    public String getLastFileName() {
        return this.lastFileName;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient startSecureSession() throws FtpProtocolException, IOException {
        if (!isConnected()) {
            throw new FtpProtocolException("Not connected yet", FtpReplyCode.BAD_SEQUENCE);
        }
        if (this.sslFact == null) {
            try {
                this.sslFact = (SSLSocketFactory) SSLSocketFactory.getDefault();
            } catch (Exception e) {
                throw new IOException(e.getLocalizedMessage());
            }
        }
        issueCommandCheck("AUTH TLS");
        try {
            Socket s = this.sslFact.createSocket(this.server, this.serverAddr.getHostName(), this.serverAddr.getPort(), true);
            this.oldSocket = this.server;
            this.server = s;
            try {
                this.out = new PrintStream((OutputStream) new BufferedOutputStream(this.server.getOutputStream()), true, encoding);
                this.in = new BufferedInputStream(this.server.getInputStream());
                issueCommandCheck("PBSZ 0");
                issueCommandCheck("PROT P");
                this.useCrypto = true;
                return this;
            } catch (UnsupportedEncodingException e2) {
                throw new InternalError(encoding + "encoding not found", e2);
            }
        } catch (SSLException ssle) {
            try {
                disconnect();
            } catch (Exception e3) {
            }
            throw ssle;
        }
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient endSecureSession() throws FtpProtocolException, IOException {
        if (!this.useCrypto) {
            return this;
        }
        issueCommandCheck("CCC");
        issueCommandCheck("PROT C");
        this.useCrypto = false;
        this.server = this.oldSocket;
        this.oldSocket = null;
        try {
            this.out = new PrintStream((OutputStream) new BufferedOutputStream(this.server.getOutputStream()), true, encoding);
            this.in = new BufferedInputStream(this.server.getInputStream());
            return this;
        } catch (UnsupportedEncodingException e) {
            throw new InternalError(encoding + "encoding not found", e);
        }
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient allocate(long size) throws FtpProtocolException, IOException {
        issueCommandCheck("ALLO " + size);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient structureMount(String struct) throws FtpProtocolException, IOException {
        issueCommandCheck("SMNT " + struct);
        return this;
    }

    @Override // sun.net.ftp.FtpClient
    public String getSystem() throws FtpProtocolException, IOException {
        issueCommandCheck("SYST");
        String resp = getResponseString();
        return resp.substring(4);
    }

    @Override // sun.net.ftp.FtpClient
    public String getHelp(String cmd) throws FtpProtocolException, IOException {
        issueCommandCheck("HELP " + cmd);
        Vector<String> resp = getResponseStrings();
        if (resp.size() == 1) {
            return resp.get(0).substring(4);
        }
        StringBuffer sb = new StringBuffer();
        for (int i = 1; i < resp.size() - 1; i++) {
            sb.append(resp.get(i).substring(3));
        }
        return sb.toString();
    }

    @Override // sun.net.ftp.FtpClient
    public sun.net.ftp.FtpClient siteCmd(String cmd) throws FtpProtocolException, IOException {
        issueCommandCheck("SITE " + cmd);
        return this;
    }
}
