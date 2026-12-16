package org.apache.xml.serializer;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
class SecuritySupport12 extends SecuritySupport {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public ClassLoader getContextClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    ClassLoader cl = Thread.currentThread().getContextClassLoader();
                    return cl;
                } catch (SecurityException e) {
                    return null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public ClassLoader getSystemClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    ClassLoader cl = ClassLoader.getSystemClassLoader();
                    return cl;
                } catch (SecurityException e) {
                    return null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public ClassLoader getParentClassLoader(final ClassLoader cl) {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.3
            @Override // java.security.PrivilegedAction
            public Object run() {
                ClassLoader parent = null;
                try {
                    parent = cl.getParent();
                } catch (SecurityException e) {
                }
                if (parent == cl) {
                    return null;
                }
                return parent;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public String getSystemProperty(final String propName) {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.4
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(propName);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public FileInputStream getFileInputStream(final File file) throws FileNotFoundException {
        try {
            return (FileInputStream) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: org.apache.xml.serializer.SecuritySupport12.5
                @Override // java.security.PrivilegedExceptionAction
                public Object run() throws FileNotFoundException {
                    return new FileInputStream(file);
                }
            });
        } catch (PrivilegedActionException e) {
            throw ((FileNotFoundException) e.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public InputStream getResourceAsStream(final ClassLoader cl, final String name) {
        return (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.6
            @Override // java.security.PrivilegedAction
            public Object run() {
                if (cl == null) {
                    InputStream ris = ClassLoader.getSystemResourceAsStream(name);
                    return ris;
                }
                InputStream ris2 = cl.getResourceAsStream(name);
                return ris2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public boolean getFileExists(final File f) {
        return ((Boolean) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.7
            @Override // java.security.PrivilegedAction
            public Object run() {
                return new Boolean(f.exists());
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.apache.xml.serializer.SecuritySupport
    public long getLastModified(final File f) {
        return ((Long) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.xml.serializer.SecuritySupport12.8
            @Override // java.security.PrivilegedAction
            public Object run() {
                return new Long(f.lastModified());
            }
        })).longValue();
    }
}
