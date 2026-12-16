package gov.nist.javax.sip.header;

import gov.nist.core.DuplicateNameValueList;
import gov.nist.core.NameValue;
import gov.nist.core.NameValueList;
import gov.nist.javax.sip.address.GenericURI;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Iterator;
import javax.sip.header.Parameters;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public abstract class ParametersHeader extends SIPHeader implements Parameters, Serializable {
    protected DuplicateNameValueList duplicates;
    protected NameValueList parameters;

    /* JADX INFO: Access modifiers changed from: protected */
    public ParametersHeader() {
        this.parameters = new NameValueList();
        this.duplicates = new DuplicateNameValueList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ParametersHeader(String str) {
        super(str);
        this.parameters = new NameValueList();
        this.duplicates = new DuplicateNameValueList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ParametersHeader(String str, boolean z) {
        super(str);
        this.parameters = new NameValueList(z);
        this.duplicates = new DuplicateNameValueList();
    }

    @Override // gov.nist.core.GenericObject
    public Object clone() {
        ParametersHeader parametersHeader = (ParametersHeader) super.clone();
        if (this.parameters != null) {
            parametersHeader.parameters = (NameValueList) this.parameters.clone();
        }
        return parametersHeader;
    }

    @Override // gov.nist.javax.sip.header.SIPHeader
    protected abstract String encodeBody();

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean equalParameters(Parameters parameters) {
        if (this == parameters) {
            return true;
        }
        Iterator<String> parameterNames = getParameterNames();
        while (parameterNames.getHasNext()) {
            String next = parameterNames.next();
            String parameter = getParameter(next);
            String parameter2 = parameters.getParameter(next);
            if ((parameter == null) ^ (parameter2 == null)) {
                return false;
            }
            if (parameter != null && !parameter.equalsIgnoreCase(parameter2)) {
                return false;
            }
        }
        Iterator parameterNames2 = parameters.getParameterNames();
        while (parameterNames2.getHasNext()) {
            String str = (String) parameterNames2.next();
            String parameter3 = parameters.getParameter(str);
            String parameter4 = getParameter(str);
            if ((parameter3 == null) ^ (parameter4 == null)) {
                return false;
            }
            if (parameter3 != null && !parameter3.equalsIgnoreCase(parameter4)) {
                return false;
            }
        }
        return true;
    }

    public String getMultiParameter(String str) {
        return this.duplicates.getParameter(str);
    }

    public Iterator<String> getMultiParameterNames() {
        return this.duplicates.getNames();
    }

    public Object getMultiParameterValue(String str) {
        return this.duplicates.getValue(str);
    }

    public DuplicateNameValueList getMultiParameters() {
        return this.duplicates;
    }

    public NameValue getNameValue(String str) {
        return this.parameters.getNameValue(str);
    }

    @Override // javax.sip.header.Parameters
    public String getParameter(String str) {
        return this.parameters.getParameter(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean getParameterAsBoolean(String str) {
        Object parameterValue = getParameterValue(str);
        if (parameterValue == null) {
            return false;
        }
        if (parameterValue instanceof Boolean) {
            return ((Boolean) parameterValue).booleanValue();
        }
        if (parameterValue instanceof String) {
            return Boolean.valueOf((String) parameterValue).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float getParameterAsFloat(String str) {
        if (getParameterValue(str) == null) {
            return -1.0f;
        }
        try {
            return getParameterValue(str) instanceof String ? Float.parseFloat(getParameter(str)) : ((Float) getParameterValue(str)).floatValue();
        } catch (NumberFormatException e2) {
            return -1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getParameterAsHexInt(String str) {
        if (getParameterValue(str) == null) {
            return -1;
        }
        try {
            return getParameterValue(str) instanceof String ? Integer.parseInt(getParameter(str), 16) : ((Integer) getParameterValue(str)).intValue();
        } catch (NumberFormatException e2) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getParameterAsInt(String str) {
        if (getParameterValue(str) == null) {
            return -1;
        }
        try {
            return getParameterValue(str) instanceof String ? Integer.parseInt(getParameter(str)) : ((Integer) getParameterValue(str)).intValue();
        } catch (NumberFormatException e2) {
            return -1;
        }
    }

    protected long getParameterAsLong(String str) {
        if (getParameterValue(str) == null) {
            return -1L;
        }
        try {
            return getParameterValue(str) instanceof String ? Long.parseLong(getParameter(str)) : ((Long) getParameterValue(str)).longValue();
        } catch (NumberFormatException e2) {
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GenericURI getParameterAsURI(String str) {
        Object parameterValue = getParameterValue(str);
        if (parameterValue instanceof GenericURI) {
            return (GenericURI) parameterValue;
        }
        try {
            return new GenericURI((String) parameterValue);
        } catch (ParseException e2) {
            return null;
        }
    }

    @Override // javax.sip.header.Parameters
    public Iterator<String> getParameterNames() {
        return this.parameters.getNames();
    }

    public Object getParameterValue(String str) {
        return this.parameters.getValue(str);
    }

    public NameValueList getParameters() {
        return this.parameters;
    }

    public boolean hasMultiParameter(String str) {
        return this.duplicates.hasNameValue(str);
    }

    public boolean hasMultiParameters() {
        return (this.duplicates == null || this.duplicates.isEmpty()) ? false : true;
    }

    public boolean hasParameter(String str) {
        return this.parameters.hasNameValue(str);
    }

    public boolean hasParameters() {
        return (this.parameters == null || this.parameters.isEmpty()) ? false : true;
    }

    public void removeMultiParameter(String str) {
        this.duplicates.delete(str);
    }

    public void removeMultiParameters() {
        this.duplicates = new DuplicateNameValueList();
    }

    @Override // javax.sip.header.Parameters
    public void removeParameter(String str) {
        this.parameters.delete(str);
    }

    public void removeParameters() {
        this.parameters = new NameValueList();
    }

    public void setMultiParameter(NameValue nameValue) {
        this.duplicates.set(nameValue);
    }

    public void setMultiParameter(String str, String str2) {
        NameValue nameValue = new NameValue();
        nameValue.setName(str);
        nameValue.setValue(str2);
        this.duplicates.set(nameValue);
    }

    public void setParameter(NameValue nameValue) {
        this.parameters.set(nameValue);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setParameter(String str, float f2) {
        Float valueOf = Float.valueOf(f2);
        NameValue nameValue = this.parameters.getNameValue(str);
        if (nameValue != null) {
            nameValue.setValueAsObject(valueOf);
        } else {
            this.parameters.set(new NameValue(str, valueOf));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setParameter(String str, int i2) {
        this.parameters.set(str, Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setParameter(String str, Object obj) {
        this.parameters.set(str, obj);
    }

    public void setParameter(String str, String str2) throws ParseException {
        NameValue nameValue = this.parameters.getNameValue(str);
        if (nameValue != null) {
            nameValue.setValueAsObject(str2);
        } else {
            this.parameters.set(new NameValue(str, str2));
        }
    }

    protected void setParameter(String str, boolean z) {
        this.parameters.set(str, Boolean.valueOf(z));
    }

    public void setParameters(NameValueList nameValueList) {
        this.parameters = nameValueList;
    }

    public void setQuotedParameter(String str, String str2) throws ParseException {
        NameValue nameValue = this.parameters.getNameValue(str);
        if (nameValue != null) {
            nameValue.setValueAsObject(str2);
            nameValue.setQuotedValue();
        } else {
            NameValue nameValue2 = new NameValue(str, str2);
            nameValue2.setQuotedValue();
            this.parameters.set(nameValue2);
        }
    }
}
