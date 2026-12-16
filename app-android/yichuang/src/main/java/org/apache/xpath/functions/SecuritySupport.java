package org.apache.xpath.functions;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class SecuritySupport {
    private static final Object securitySupport;

    static {
        SecuritySupport ss = null;
        try {
            Class.forName("java.security.AccessController");
            ss = new SecuritySupport12();
        } catch (Exception e) {
            if (0 == 0) {
                ss = new SecuritySupport();
            }
        } catch (Throwable th) {
            if (0 == 0) {
                ss = new SecuritySupport();
            }
            securitySupport = ss;
            throw th;
        }
        securitySupport = ss;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SecuritySupport getInstance() {
        return (SecuritySupport) securitySupport;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClassLoader getContextClassLoader() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClassLoader getSystemClassLoader() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClassLoader getParentClassLoader(ClassLoader cl) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getSystemProperty(String propName) {
        return System.getProperty(propName);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileInputStream getFileInputStream(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InputStream getResourceAsStream(ClassLoader cl, String name) {
        if (cl == null) {
            InputStream ris = ClassLoader.getSystemResourceAsStream(name);
            return ris;
        }
        InputStream ris2 = cl.getResourceAsStream(name);
        return ris2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getFileExists(File f) {
        return f.exists();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getLastModified(File f) {
        return f.lastModified();
    }
}
