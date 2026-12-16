package org.apache.xml.utils;

import java.util.StringTokenizer;
import java.util.Vector;
import javax.xml.transform.Source;
import javax.xml.transform.TransformerException;
import javax.xml.transform.URIResolver;
import javax.xml.transform.sax.SAXSource;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class StylesheetPIHandler extends DefaultHandler {
    String m_baseID;
    String m_charset;
    String m_media;
    Vector m_stylesheets = new Vector();
    String m_title;
    URIResolver m_uriResolver;

    public void setURIResolver(URIResolver resolver) {
        this.m_uriResolver = resolver;
    }

    public URIResolver getURIResolver() {
        return this.m_uriResolver;
    }

    public StylesheetPIHandler(String baseID, String media, String title, String charset) {
        this.m_baseID = baseID;
        this.m_media = media;
        this.m_title = title;
        this.m_charset = charset;
    }

    public Source getAssociatedStylesheet() {
        int sz = this.m_stylesheets.size();
        if (sz > 0) {
            Source source = (Source) this.m_stylesheets.elementAt(sz - 1);
            return source;
        }
        return null;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String target, String data) throws SAXException {
        Source source;
        if (target.equals("xml-stylesheet")) {
            String href = null;
            String type = null;
            String title = null;
            String media = null;
            String charset = null;
            boolean alternate = false;
            StringTokenizer tokenizer = new StringTokenizer(data, " \t=\n", true);
            boolean lookedAhead = false;
            Source source2 = null;
            String token = "";
            while (tokenizer.hasMoreTokens()) {
                if (!lookedAhead) {
                    token = tokenizer.nextToken();
                } else {
                    lookedAhead = false;
                }
                if (!tokenizer.hasMoreTokens() || (!token.equals(" ") && !token.equals("\t") && !token.equals("="))) {
                    String name = token;
                    boolean alternate2 = alternate;
                    if (name.equals("type")) {
                        String token2 = tokenizer.nextToken();
                        while (tokenizer.hasMoreTokens() && (token2.equals(" ") || token2.equals("\t") || token2.equals("="))) {
                            token2 = tokenizer.nextToken();
                        }
                        type = token2.substring(1, token2.length() - 1);
                        token = token2;
                        alternate = alternate2;
                    } else if (name.equals(org.apache.xalan.templates.Constants.ATTRNAME_HREF)) {
                        String token3 = tokenizer.nextToken();
                        while (tokenizer.hasMoreTokens() && (token3.equals(" ") || token3.equals("\t") || token3.equals("="))) {
                            token3 = tokenizer.nextToken();
                        }
                        String href2 = token3;
                        if (tokenizer.hasMoreTokens()) {
                            token3 = tokenizer.nextToken();
                            while (token3.equals("=") && tokenizer.hasMoreTokens()) {
                                href2 = href2 + token3 + tokenizer.nextToken();
                                if (!tokenizer.hasMoreTokens()) {
                                    break;
                                }
                                token3 = tokenizer.nextToken();
                                lookedAhead = true;
                            }
                        }
                        String href3 = href2.substring(1, href2.length() - 1);
                        try {
                            if (this.m_uriResolver != null) {
                                source = this.m_uriResolver.resolve(href3, this.m_baseID);
                            } else {
                                href3 = SystemIDResolver.getAbsoluteURI(href3, this.m_baseID);
                                source = new SAXSource(new InputSource(href3));
                            }
                            source2 = source;
                            href = href3;
                            token = token3;
                            alternate = alternate2;
                        } catch (TransformerException te) {
                            throw new SAXException(te);
                        }
                    } else if (name.equals("title")) {
                        String token4 = tokenizer.nextToken();
                        while (tokenizer.hasMoreTokens() && (token4.equals(" ") || token4.equals("\t") || token4.equals("="))) {
                            token4 = tokenizer.nextToken();
                        }
                        title = token4.substring(1, token4.length() - 1);
                        token = token4;
                        alternate = alternate2;
                    } else if (name.equals("media")) {
                        String token5 = tokenizer.nextToken();
                        while (tokenizer.hasMoreTokens() && (token5.equals(" ") || token5.equals("\t") || token5.equals("="))) {
                            token5 = tokenizer.nextToken();
                        }
                        media = token5.substring(1, token5.length() - 1);
                        token = token5;
                        alternate = alternate2;
                    } else if (name.equals("charset")) {
                        String token6 = tokenizer.nextToken();
                        while (tokenizer.hasMoreTokens() && (token6.equals(" ") || token6.equals("\t") || token6.equals("="))) {
                            token6 = tokenizer.nextToken();
                        }
                        charset = token6.substring(1, token6.length() - 1);
                        token = token6;
                        alternate = alternate2;
                    } else if (name.equals("alternate")) {
                        String token7 = tokenizer.nextToken();
                        while (tokenizer.hasMoreTokens() && (token7.equals(" ") || token7.equals("\t") || token7.equals("="))) {
                            token7 = tokenizer.nextToken();
                        }
                        token = token7;
                        alternate = token7.substring(1, token7.length() - 1).equals("yes");
                    } else {
                        alternate = alternate2;
                    }
                }
            }
            if (type != null) {
                if ((type.equals("text/xsl") || type.equals("text/xml") || type.equals("application/xml+xslt")) && href != null) {
                    if (this.m_media != null && (media == null || !media.equals(this.m_media))) {
                        return;
                    }
                    if (this.m_charset != null && (charset == null || !charset.equals(this.m_charset))) {
                        return;
                    }
                    if (this.m_title != null && (title == null || !title.equals(this.m_title))) {
                        return;
                    }
                    this.m_stylesheets.addElement(source2);
                }
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        throw new StopParseException();
    }

    public void setBaseId(String baseId) {
        this.m_baseID = baseId;
    }

    public String getBaseId() {
        return this.m_baseID;
    }
}
