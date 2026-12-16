package org.apache.harmony.xml.dom;

import java.util.Map;
import java.util.TreeMap;
import org.w3c.dom.DOMConfiguration;
import org.w3c.dom.DOMErrorHandler;
import org.w3c.dom.DOMException;
import org.w3c.dom.DOMStringList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class DOMConfigurationImpl implements DOMConfiguration {
    private static final Map<String, Parameter> PARAMETERS = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    private DOMErrorHandler errorHandler;
    private String schemaLocation;
    private String schemaType;
    private boolean cdataSections = true;
    private boolean comments = true;
    private boolean datatypeNormalization = false;
    private boolean entities = true;
    private boolean namespaces = true;
    private boolean splitCdataSections = true;
    private boolean validate = false;
    private boolean wellFormed = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface Parameter {
        boolean canSet(DOMConfigurationImpl dOMConfigurationImpl, Object obj);

        Object get(DOMConfigurationImpl dOMConfigurationImpl);

        void set(DOMConfigurationImpl dOMConfigurationImpl, Object obj);
    }

    static {
        PARAMETERS.put("canonical-form", new FixedParameter(false));
        PARAMETERS.put("cdata-sections", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.1
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.cdataSections);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.cdataSections = ((Boolean) value).booleanValue();
            }
        });
        PARAMETERS.put("check-character-normalization", new FixedParameter(false));
        PARAMETERS.put("comments", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.2
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.comments);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.comments = ((Boolean) value).booleanValue();
            }
        });
        PARAMETERS.put("datatype-normalization", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.3
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.datatypeNormalization);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                if (((Boolean) value).booleanValue()) {
                    config.datatypeNormalization = true;
                    config.validate = true;
                } else {
                    config.datatypeNormalization = false;
                }
            }
        });
        PARAMETERS.put("element-content-whitespace", new FixedParameter(true));
        PARAMETERS.put("entities", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.4
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.entities);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.entities = ((Boolean) value).booleanValue();
            }
        });
        PARAMETERS.put("error-handler", new Parameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.5
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return config.errorHandler;
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.errorHandler = (DOMErrorHandler) value;
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public boolean canSet(DOMConfigurationImpl config, Object value) {
                return value == null || (value instanceof DOMErrorHandler);
            }
        });
        PARAMETERS.put("infoset", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.6
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(!config.entities && !config.datatypeNormalization && !config.cdataSections && config.wellFormed && config.comments && config.namespaces);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                if (((Boolean) value).booleanValue()) {
                    config.entities = false;
                    config.datatypeNormalization = false;
                    config.cdataSections = false;
                    config.wellFormed = true;
                    config.comments = true;
                    config.namespaces = true;
                }
            }
        });
        PARAMETERS.put("namespaces", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.7
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.namespaces);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.namespaces = ((Boolean) value).booleanValue();
            }
        });
        PARAMETERS.put("namespace-declarations", new FixedParameter(true));
        PARAMETERS.put("normalize-characters", new FixedParameter(false));
        PARAMETERS.put("schema-location", new Parameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.8
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return config.schemaLocation;
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.schemaLocation = (String) value;
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public boolean canSet(DOMConfigurationImpl config, Object value) {
                return value == null || (value instanceof String);
            }
        });
        PARAMETERS.put("schema-type", new Parameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.9
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return config.schemaType;
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.schemaType = (String) value;
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public boolean canSet(DOMConfigurationImpl config, Object value) {
                return value == null || (value instanceof String);
            }
        });
        PARAMETERS.put("split-cdata-sections", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.10
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.splitCdataSections);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.splitCdataSections = ((Boolean) value).booleanValue();
            }
        });
        PARAMETERS.put("validate", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.11
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.validate);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.validate = ((Boolean) value).booleanValue();
            }
        });
        PARAMETERS.put("validate-if-schema", new FixedParameter(false));
        PARAMETERS.put("well-formed", new BooleanParameter() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.12
            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public Object get(DOMConfigurationImpl config) {
                return Boolean.valueOf(config.wellFormed);
            }

            @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
            public void set(DOMConfigurationImpl config, Object value) {
                config.wellFormed = ((Boolean) value).booleanValue();
            }
        });
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    static class FixedParameter implements Parameter {
        final Object onlyValue;

        FixedParameter(Object onlyValue) {
            this.onlyValue = onlyValue;
        }

        @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
        public Object get(DOMConfigurationImpl config) {
            return this.onlyValue;
        }

        @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
        public void set(DOMConfigurationImpl config, Object value) {
            if (!this.onlyValue.equals(value)) {
                throw new DOMException((short) 9, "Unsupported value: " + value);
            }
        }

        @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
        public boolean canSet(DOMConfigurationImpl config, Object value) {
            return this.onlyValue.equals(value);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    static abstract class BooleanParameter implements Parameter {
        BooleanParameter() {
        }

        @Override // org.apache.harmony.xml.dom.DOMConfigurationImpl.Parameter
        public boolean canSet(DOMConfigurationImpl config, Object value) {
            return value instanceof Boolean;
        }
    }

    @Override // org.w3c.dom.DOMConfiguration
    public boolean canSetParameter(String name, Object value) {
        Parameter parameter = PARAMETERS.get(name);
        return parameter != null && parameter.canSet(this, value);
    }

    @Override // org.w3c.dom.DOMConfiguration
    public void setParameter(String name, Object value) throws DOMException {
        Parameter parameter = PARAMETERS.get(name);
        if (parameter == null) {
            throw new DOMException((short) 8, "No such parameter: " + name);
        }
        try {
            parameter.set(this, value);
        } catch (ClassCastException e) {
            throw new DOMException((short) 17, "Invalid type for " + name + ": " + value.getClass());
        } catch (NullPointerException e2) {
            throw new DOMException((short) 17, "Null not allowed for " + name);
        }
    }

    @Override // org.w3c.dom.DOMConfiguration
    public Object getParameter(String name) throws DOMException {
        Parameter parameter = PARAMETERS.get(name);
        if (parameter == null) {
            throw new DOMException((short) 8, "No such parameter: " + name);
        }
        return parameter.get(this);
    }

    @Override // org.w3c.dom.DOMConfiguration
    public DOMStringList getParameterNames() {
        return internalGetParameterNames();
    }

    private static DOMStringList internalGetParameterNames() {
        final String[] result = (String[]) PARAMETERS.keySet().toArray(new String[PARAMETERS.size()]);
        return new DOMStringList() { // from class: org.apache.harmony.xml.dom.DOMConfigurationImpl.13
            @Override // org.w3c.dom.DOMStringList
            public String item(int index) {
                if (index < result.length) {
                    return result[index];
                }
                return null;
            }

            @Override // org.w3c.dom.DOMStringList
            public int getLength() {
                return result.length;
            }

            @Override // org.w3c.dom.DOMStringList
            public boolean contains(String str) {
                return DOMConfigurationImpl.PARAMETERS.containsKey(str);
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7 A[LOOP:1: B:41:0x00b5->B:42:0x00b7, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void normalize(org.w3c.dom.Node r5) {
        /*
            r4 = this;
            short r0 = r5.getNodeType()
            java.lang.String r1 = "wf-invalid-character"
            r2 = 2
            switch(r0) {
                case 1: goto L99;
                case 2: goto L8e;
                case 3: goto L7f;
                case 4: goto L57;
                case 5: goto L55;
                case 6: goto L55;
                case 7: goto L49;
                case 8: goto L29;
                case 9: goto Lb1;
                case 10: goto L55;
                case 11: goto Lb1;
                case 12: goto L55;
                default: goto La;
            }
        La:
            org.w3c.dom.DOMException r0 = new org.w3c.dom.DOMException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported node type "
            java.lang.StringBuilder r1 = r1.append(r2)
            short r2 = r5.getNodeType()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 9
            r0.<init>(r2, r1)
            throw r0
        L29:
            r0 = r5
            org.apache.harmony.xml.dom.CommentImpl r0 = (org.apache.harmony.xml.dom.CommentImpl) r0
            boolean r3 = r4.comments
            if (r3 != 0) goto L39
            org.w3c.dom.Node r1 = r0.getParentNode()
            r1.removeChild(r0)
            goto Lc1
        L39:
            boolean r3 = r0.containsDashDash()
            if (r3 == 0) goto L42
            r4.report(r2, r1)
        L42:
            java.lang.StringBuffer r1 = r0.buffer
            r4.checkTextValidity(r1)
            goto Lc1
        L49:
            r0 = r5
            org.apache.harmony.xml.dom.ProcessingInstructionImpl r0 = (org.apache.harmony.xml.dom.ProcessingInstructionImpl) r0
            java.lang.String r0 = r0.getData()
            r4.checkTextValidity(r0)
            goto Lc1
        L55:
            goto Lc1
        L57:
            r0 = r5
            org.apache.harmony.xml.dom.CDATASectionImpl r0 = (org.apache.harmony.xml.dom.CDATASectionImpl) r0
            boolean r3 = r4.cdataSections
            if (r3 == 0) goto L7b
            boolean r3 = r0.needsSplitting()
            if (r3 == 0) goto L75
            boolean r3 = r4.splitCdataSections
            if (r3 == 0) goto L72
            r0.split()
            java.lang.String r1 = "cdata-sections-splitted"
            r2 = 1
            r4.report(r2, r1)
            goto L75
        L72:
            r4.report(r2, r1)
        L75:
            java.lang.StringBuffer r1 = r0.buffer
            r4.checkTextValidity(r1)
            goto Lc1
        L7b:
            org.apache.harmony.xml.dom.TextImpl r5 = r0.replaceWithText()
        L7f:
            r0 = r5
            org.apache.harmony.xml.dom.TextImpl r0 = (org.apache.harmony.xml.dom.TextImpl) r0
            org.apache.harmony.xml.dom.TextImpl r0 = r0.minimize()
            if (r0 == 0) goto Lc1
            java.lang.StringBuffer r1 = r0.buffer
            r4.checkTextValidity(r1)
            goto Lc1
        L8e:
            r0 = r5
            org.apache.harmony.xml.dom.AttrImpl r0 = (org.apache.harmony.xml.dom.AttrImpl) r0
            java.lang.String r0 = r0.getValue()
            r4.checkTextValidity(r0)
            goto Lc1
        L99:
            r0 = r5
            org.apache.harmony.xml.dom.ElementImpl r0 = (org.apache.harmony.xml.dom.ElementImpl) r0
            org.w3c.dom.NamedNodeMap r1 = r0.getAttributes()
            r2 = 0
        La1:
            int r3 = r1.getLength()
            if (r2 >= r3) goto Lb1
            org.w3c.dom.Node r3 = r1.item(r2)
            r4.normalize(r3)
            int r2 = r2 + 1
            goto La1
        Lb1:
            org.w3c.dom.Node r0 = r5.getFirstChild()
        Lb5:
            if (r0 == 0) goto Lc0
            org.w3c.dom.Node r1 = r0.getNextSibling()
            r4.normalize(r0)
            r0 = r1
            goto Lb5
        Lc0:
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.harmony.xml.dom.DOMConfigurationImpl.normalize(org.w3c.dom.Node):void");
    }

    private void checkTextValidity(CharSequence s) {
        if (this.wellFormed && !isValid(s)) {
            report((short) 2, "wf-invalid-character");
        }
    }

    private boolean isValid(CharSequence text) {
        int i = 0;
        while (true) {
            boolean valid = true;
            if (i >= text.length()) {
                return true;
            }
            char c = text.charAt(i);
            if (c != '\t' && c != '\n' && c != '\r' && ((c < ' ' || c > 55295) && (c < 57344 || c > 65533))) {
                valid = false;
            }
            if (!valid) {
                return false;
            }
            i++;
        }
    }

    private void report(short severity, String type) {
        if (this.errorHandler != null) {
            this.errorHandler.handleError(new DOMErrorImpl(severity, type));
        }
    }
}
