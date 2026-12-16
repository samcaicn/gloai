package gov.nist.javax.sip.address;

import gov.nist.core.Separators;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public final class UserInfo extends NetObject {
    public static final int TELEPHONE_SUBSCRIBER = 1;
    public static final int USER = 2;
    private static final long serialVersionUID = 7268593273924256144L;
    protected String password;
    protected String user;
    protected int userType;

    public void clearPassword() {
        this.password = null;
    }

    @Override // gov.nist.core.GenericObject
    public String encode() {
        return encode(new StringBuffer()).toString();
    }

    @Override // gov.nist.core.GenericObject
    public StringBuffer encode(StringBuffer stringBuffer) {
        if (this.password != null) {
            stringBuffer.append(this.user).append(":").append(this.password);
        } else {
            stringBuffer.append(this.user);
        }
        return stringBuffer;
    }

    @Override // gov.nist.javax.sip.address.NetObject, gov.nist.core.GenericObject
    public boolean equals(Object obj) {
        if (getClass() != obj.getClass()) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        if (this.userType != userInfo.userType || !this.user.equalsIgnoreCase(userInfo.user)) {
            return false;
        }
        if (this.password != null && userInfo.password == null) {
            return false;
        }
        if (userInfo.password != null && this.password == null) {
            return false;
        }
        if (this.password == userInfo.password) {
            return true;
        }
        return this.password.equals(userInfo.password);
    }

    public String getPassword() {
        return this.password;
    }

    public String getUser() {
        return this.user;
    }

    public int getUserType() {
        return this.userType;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUser(String str) {
        this.user = str;
        if (str == null || (str.indexOf(Separators.POUND) < 0 && str.indexOf(";") < 0)) {
            setUserType(2);
        } else {
            setUserType(1);
        }
    }

    public void setUserType(int i2) throws IllegalArgumentException {
        if (i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("Parameter not in range");
        }
        this.userType = i2;
    }
}
