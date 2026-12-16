package org.apache.xml.utils;

import java.util.Hashtable;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.XMLReader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class XMLReaderManager {
    private static final String NAMESPACES_FEATURE = "http://xml.org/sax/features/namespaces";
    private static final String NAMESPACE_PREFIXES_FEATURE = "http://xml.org/sax/features/namespace-prefixes";
    private static SAXParserFactory m_parserFactory;
    private static final XMLReaderManager m_singletonManager = new XMLReaderManager();
    private Hashtable m_inUse;
    private ThreadLocal m_readers;

    private XMLReaderManager() {
    }

    public static XMLReaderManager getInstance() {
        return m_singletonManager;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:2|3|(1:5)|6|(1:8)|9|(1:11)(1:51)|(2:16|17)|20|21|22|23|24|(1:26)|17) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:(2:16|17)|20|21|22|23|24|(1:26)|17) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x004c, code lost:
    
        if (org.apache.xml.utils.XMLReaderManager.m_parserFactory == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004e, code lost:
    
        org.apache.xml.utils.XMLReaderManager.m_parserFactory = javax.xml.parsers.SAXParserFactory.newInstance();
        org.apache.xml.utils.XMLReaderManager.m_parserFactory.setNamespaceAware(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0063, code lost:
    
        r0 = org.apache.xml.utils.XMLReaderManager.m_parserFactory.newSAXParser().getXMLReader();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0072, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0074, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0086, code lost:
    
        r1 = e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized org.xml.sax.XMLReader getXMLReader() throws org.xml.sax.SAXException {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.ThreadLocal r0 = r6.m_readers     // Catch: java.lang.Throwable -> L97
            if (r0 != 0) goto Lc
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal     // Catch: java.lang.Throwable -> L97
            r0.<init>()     // Catch: java.lang.Throwable -> L97
            r6.m_readers = r0     // Catch: java.lang.Throwable -> L97
        Lc:
            java.util.Hashtable r0 = r6.m_inUse     // Catch: java.lang.Throwable -> L97
            if (r0 != 0) goto L17
            java.util.Hashtable r0 = new java.util.Hashtable     // Catch: java.lang.Throwable -> L97
            r0.<init>()     // Catch: java.lang.Throwable -> L97
            r6.m_inUse = r0     // Catch: java.lang.Throwable -> L97
        L17:
            java.lang.ThreadLocal r0 = r6.m_readers     // Catch: java.lang.Throwable -> L97
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L97
            org.xml.sax.XMLReader r0 = (org.xml.sax.XMLReader) r0     // Catch: java.lang.Throwable -> L97
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L25
            r3 = r2
            goto L26
        L25:
            r3 = r1
        L26:
            if (r3 == 0) goto L3b
            java.util.Hashtable r4 = r6.m_inUse     // Catch: java.lang.Throwable -> L97
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L97
            if (r4 != r5) goto L33
            goto L3b
        L33:
            java.util.Hashtable r1 = r6.m_inUse     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L97
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L97
            goto L84
        L3b:
            org.xml.sax.XMLReader r4 = org.xml.sax.helpers.XMLReaderFactory.createXMLReader()     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L47 java.lang.Exception -> L49 java.lang.Throwable -> L97
            r0 = r4
            goto L65
        L41:
            r1 = move-exception
            goto L76
        L43:
            r1 = move-exception
            goto L75
        L45:
            r1 = move-exception
            goto L87
        L47:
            r1 = move-exception
            goto L91
        L49:
            r4 = move-exception
            javax.xml.parsers.SAXParserFactory r5 = org.apache.xml.utils.XMLReaderManager.m_parserFactory     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            if (r5 != 0) goto L59
            javax.xml.parsers.SAXParserFactory r5 = javax.xml.parsers.SAXParserFactory.newInstance()     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            org.apache.xml.utils.XMLReaderManager.m_parserFactory = r5     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            javax.xml.parsers.SAXParserFactory r5 = org.apache.xml.utils.XMLReaderManager.m_parserFactory     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            r5.setNamespaceAware(r2)     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
        L59:
            javax.xml.parsers.SAXParserFactory r5 = org.apache.xml.utils.XMLReaderManager.m_parserFactory     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            javax.xml.parsers.SAXParser r5 = r5.newSAXParser()     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            org.xml.sax.XMLReader r5 = r5.getXMLReader()     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L72 java.lang.Throwable -> L97
            r0 = r5
        L65:
            java.lang.String r4 = "http://xml.org/sax/features/namespaces"
            r0.setFeature(r4, r2)     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L47 org.xml.sax.SAXException -> L70 java.lang.Throwable -> L97
            java.lang.String r2 = "http://xml.org/sax/features/namespace-prefixes"
            r0.setFeature(r2, r1)     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.FactoryConfigurationError -> L45 javax.xml.parsers.ParserConfigurationException -> L47 org.xml.sax.SAXException -> L70 java.lang.Throwable -> L97
            goto L75
        L70:
            r1 = move-exception
            goto L75
        L72:
            r1 = move-exception
            throw r1     // Catch: java.lang.AbstractMethodError -> L41 java.lang.NoSuchMethodError -> L43 javax.xml.parsers.ParserConfigurationException -> L47 javax.xml.parsers.FactoryConfigurationError -> L86 java.lang.Throwable -> L97
        L75:
        L76:
            if (r3 != 0) goto L84
            java.lang.ThreadLocal r1 = r6.m_readers     // Catch: java.lang.Throwable -> L97
            r1.set(r0)     // Catch: java.lang.Throwable -> L97
            java.util.Hashtable r1 = r6.m_inUse     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L97
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L97
        L84:
            monitor-exit(r6)
            return r0
        L86:
            r1 = move-exception
        L87:
            org.xml.sax.SAXException r2 = new org.xml.sax.SAXException     // Catch: java.lang.Throwable -> L97
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L97
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L97
            throw r2     // Catch: java.lang.Throwable -> L97
        L91:
            org.xml.sax.SAXException r2 = new org.xml.sax.SAXException     // Catch: java.lang.Throwable -> L97
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L97
            throw r2     // Catch: java.lang.Throwable -> L97
        L97:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.utils.XMLReaderManager.getXMLReader():org.xml.sax.XMLReader");
    }

    public synchronized void releaseXMLReader(XMLReader reader) {
        if (this.m_readers.get() == reader && reader != null) {
            this.m_inUse.remove(reader);
        }
    }
}
